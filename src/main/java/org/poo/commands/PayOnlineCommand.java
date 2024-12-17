package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commandUtils.Command;
import org.poo.exceptions.CardNotFound;
import org.poo.exceptions.ExchangeAmount;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;
import org.poo.user.Account;
import org.poo.user.Card;

import java.util.ArrayList;

public class PayOnlineCommand extends Command {
    private String email;
    private String currency;
    private double amount;
    private String description;
    private String cardNumber;
    private String commerciant;
    private int timestamp;
    private ArrayList<User> users;
    private ArrayList<Exchange> exchangeRates;
    private ValidatorContext context;
    private ArrayNode output;
    private double convertedAmount;
    ObjectMapper objectMapper = new ObjectMapper();

    public void setEmailCommand(String email) {
        this.email = email;
    }

    public void setCurrencyCommand(String currency) {
        this.currency = currency;
    }

    public void setAmountCommand(double amount) {
        this.amount = amount;
    }

    public void setDescriptionCommand(String description) {
        this.description = description;
    }

    public void setCardNumberCommand(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCommerciantCommand(String commerciant) {
        this.commerciant = commerciant;
    }

    public void setTimestampCommand(int timestamp) {
        this.timestamp = timestamp;
    }

    public void setUsersCommand(ArrayList<User> users) {
        this.users = users;
    }

    public void setExchangeRatesCommand(ArrayList<Exchange> exchangeRates) {
        this.exchangeRates = exchangeRates;
    }

    public void setContextCommand(ValidatorContext context) {
        this.context = context;
    }

    public void setOutputCommand(ArrayNode output) {
        this.output = output;
    }

    public void setConvertedAmountCommand(double convertedAmount) {
        this.convertedAmount = convertedAmount;
    }

    @Override
    public void execute() {
        User user = null;
        for (User commandUser : users) {
            if (commandUser.getEmail().equals(email)) {
                user = commandUser;
                break;
            }
        }

        if(user == null) {
            return;
        }

        if(user.getAccounts() == null) {
            return;
        }

        boolean cardFound = false;
        for(Account account : user.getAccounts()) {
            if(account.getCards() == null || account.getCards().get(account.getIBAN()) == null) {
                continue;
            }

            if (!account.getCurrency().equals(currency)) {
                this.setExchangeRates(exchangeRates);
                this.setAmount(amount);
                this.setCurrency(currency);
                context.setValidator(new ExchangeAmount());
                double[] convertedAmount = new double[1];
                context.validate(this, user, output, account, convertedAmount);
                this.setConvertedAmountCommand(convertedAmount[0]);
            }

            double finalAmount = convertedAmount != 0 ? convertedAmount : amount;

            for(Card card : account.getCards().get(account.getIBAN())) {
                if(card.getCardNumber().equals(cardNumber)) {
                    if(card.getStatus().equals("frozen")) {
                        ObjectNode transaction = objectMapper.createObjectNode();
                        transaction.put("timestamp", timestamp);
                        transaction.put("description", "The card is frozen");
                        user.addTransaction(transaction);
                        return;
                    }
                    if(account.getBalance() >= finalAmount) {
                        account.setBalance(account.getBalance() - finalAmount);
                        if (card.isOneTime()) {
                            account.getCards().get(account.getIBAN()).remove(card);
                            CreateOneTimeCardCommand newCard = new CreateOneTimeCardCommand();
                            newCard.setEmailCommand(email);
                            newCard.setAccountCommand(account.getIBAN());
                            newCard.setStatusCommand("active");
                            newCard.setUsersCommand(users);
                            newCard.execute();
                        }
                        ObjectNode transaction = objectMapper.createObjectNode();
                        transaction.put("timestamp", timestamp);
                        transaction.put("description", "Card payment");
                        transaction.put("commerciant", commerciant);
                        transaction.put("amount", finalAmount);
                        user.addTransaction(transaction);
                        return;
                    }
                    ObjectNode transaction = objectMapper.createObjectNode();
                    transaction.put("timestamp", timestamp);
                    transaction.put("description", "Insufficient funds");
                    user.addTransaction(transaction);
                    cardFound = true;
                }
            }
        }

        if (!cardFound) {
            this.setTimestamp(timestamp);
            context.setValidator(new CardNotFound());
            context.validate(this, user, output, null, null);
        }
    }
}
