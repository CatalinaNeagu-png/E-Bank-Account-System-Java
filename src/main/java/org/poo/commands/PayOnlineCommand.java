package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.CardNotFound;
import org.poo.exceptions.ExchangeAmount;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;
import org.poo.userUtils.Card;
import org.poo.userUtils.Transaction;

import java.util.ArrayList;

@Data
public final class PayOnlineCommand extends Command {
    private String email;
    private String command;
    private String currency;
    private double amount;
    private String cardNumber;
    private String commerciant;
    private int timestamp;
    private ArrayList<User> users;
    private ArrayList<Exchange> exchangeRates;
    private ValidatorContext context;
    private ArrayNode output;
    private double convertedAmount;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void execute() {
        User user = null;
        for (User commandUser : users) {
            if (commandUser.getEmail().equals(email)) {
                user = commandUser;
                break;
            }
        }

        if (user == null) {
            return;
        }

        if (user.getAccounts() == null) {
            return;
        }

        boolean cardFound = false;
        for (Account account : user.getAccounts()) {
            if (account.getCards() == null || account.getCards().get(account.getIBAN()) == null) {
                continue;
            }

            if (account.getTransactions() == null) {
                account.setTransactions(new ArrayList<>());
            }

            if (!account.getCurrency().equals(currency)) {
                this.setExchangeRates(exchangeRates);
                this.setAmount(amount);
                this.setCurrency(currency);
                context.setValidator(new ExchangeAmount());
                double[] convertAmount = new double[1];
                context.validate(this, user, output, account, convertAmount);
                this.setConvertedAmount(convertAmount[0]);
            }

            double finalAmount = convertedAmount != 0 ? convertedAmount : amount;

            for (Card card : account.getCards().get(account.getIBAN())) {
                if (card.getCardNumber().equals(cardNumber)) {
                    if (card.getStatus().equals("frozen")) {
                        ObjectNode transaction = objectMapper.createObjectNode();
                        transaction.put("timestamp", timestamp);
                        transaction.put("description", "The card is frozen");
                        user.addTransaction(transaction);
                        return;
                    }
                    if (account.getBalance() >= finalAmount) {
                        account.setBalance(account.getBalance() - finalAmount);
                        ObjectNode transaction = objectMapper.createObjectNode();
                        transaction.put("timestamp", timestamp);
                        transaction.put("description", "Card payment");
                        transaction.put("commerciant", commerciant);
                        transaction.put("amount", finalAmount);
                        user.addTransaction(transaction);
                        if (card.isOneTime()) {
                            account.getCards().get(account.getIBAN()).remove(card);

                            ObjectNode destroyCard = objectMapper.createObjectNode();
                            destroyCard.put("timestamp", timestamp);
                            destroyCard.put("account", account.getIBAN());
                            destroyCard.put("card", card.getCardNumber());
                            destroyCard.put("cardHolder", email);
                            destroyCard.put("description", "The card has been destroyed");
                            user.addTransaction(destroyCard);

                            CreateOneTimeCardCommand newCard = new CreateOneTimeCardCommand();
                            newCard.setEmail(email);
                            newCard.setTimestamp(timestamp);
                            newCard.setAccount(account.getIBAN());
                            newCard.setStatus("active");
                            newCard.setUsers(users);
                            newCard.execute();
                        }

                        account.getTransactions().add(new Transaction(email, account.getIBAN(),
                                commerciant, "Card payment", finalAmount, timestamp));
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
            this.setCommand(command);
            context.setValidator(new CardNotFound());
            context.validate(this, user, output, null, null);
        }
    }
}
