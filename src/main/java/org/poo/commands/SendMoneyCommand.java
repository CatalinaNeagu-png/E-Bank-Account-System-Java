package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.ExchangeAmount;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

import java.util.ArrayList;

@Data
public final class SendMoneyCommand extends Command {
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
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void execute() {
        User userSender = null;
        User userReceiver = null;
        Account sender = null;
        Account receiver = null;

        for (User user : users) {
            if (user.getAccounts() == null) {
                continue;
            }

            for (Account account : user.getAccounts()) {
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
            ObjectNode transaction = objectMapper.createObjectNode();
            transaction.put("timestamp", timestamp);
            transaction.put("description", "Insufficient funds");
            userSender.addTransaction(transaction);
            return;
        }

        if (!sender.getCurrency().equals(receiver.getCurrency())) {
            this.setExchangeRates(exchangeRates);
            this.setAmount(amount);
            this.setCurrency(sender.getCurrency());
            context.setValidator(new ExchangeAmount());
            double[] convertAmount = new double[1];
            context.validate(this, userSender, output, receiver, convertAmount);
            this.setConvertedAmount(convertAmount[0]);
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
        transactionReceiver.put("amount", finalAmount + " " + receiver.getCurrency());
        transactionReceiver.put("transferType", "received");
        userReceiver.addTransaction(transactionReceiver);
    }
}
