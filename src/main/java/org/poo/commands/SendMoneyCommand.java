package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commandUtils.Command;
import org.poo.exceptions.ExchangeAmount;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;
import org.poo.user.Account;

import java.util.ArrayList;

public class SendMoneyCommand extends Command {
    private String email;
    private String accountFrom;
    private String accountTo;
    private double amount;
    private String description;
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

    public void setAccountFromCommand(String accountFrom) {
        this.accountFrom = accountFrom;
    }

    public void setAccountToCommand(String accountTo) {
        this.accountTo = accountTo;
    }

    public void setAmountCommand(double amount) {
        this.amount = amount;
    }

    public void setDescriptionCommand(String description) {
        this.description = description;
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
        User userSender = null;
        User userReceiver = null;
        Account sender = null;
        Account receiver = null;

        for (User user : users) {
            if(user.getAccounts() == null) {
                continue;
            }

            for(Account account : user.getAccounts()) {
                if (account.getIBAN().equals(accountFrom)) {
                    userSender = user;
                    sender = account;
                }
                if (account.getIBAN().equals(accountTo)) {
                    userReceiver = user;
                    receiver = account;
                }
            }
        }

        if (sender == null || receiver == null) {
            return;
        }

        if (sender.getBalance() < amount) {
            return;
        }

        if(!sender.getCurrency().equals(receiver.getCurrency())) {
            this.setExchangeRates(exchangeRates);
            this.setAmount(amount);
            this.setCurrency(sender.getCurrency());
            context.setValidator(new ExchangeAmount());
            double[] convertedAmount = new double[1];
            context.validate(this, userSender, output, receiver, convertedAmount);
            this.setConvertedAmountCommand(convertedAmount[0]);
        }

        double finalAmount = convertedAmount != 0 ? convertedAmount : amount;

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + finalAmount);

        ObjectNode transactionSender = objectMapper.createObjectNode();
        transactionSender.put("timestamp", timestamp);
        transactionSender.put("description", description);
        transactionSender.put("senderIBAN", sender.getIBAN());
        transactionSender.put("receiverIBAN", receiver.getIBAN());
        transactionSender.put("amount", amount + " " + sender.getCurrency());
        transactionSender.put("transferType", "sent");
        userSender.addTransaction(transactionSender);

        ObjectNode transactionReceiver = objectMapper.createObjectNode();
        transactionReceiver.put("timestamp", timestamp);
        transactionReceiver.put("description", description);
        transactionReceiver.put("senderIBAN", sender.getIBAN());
        transactionReceiver.put("receiverIBAN", receiver.getIBAN());
        transactionReceiver.put("amount", amount + " " + sender.getCurrency());
        transactionReceiver.put("transferType", "received");
        userReceiver.addTransaction(transactionReceiver);
    }


}
