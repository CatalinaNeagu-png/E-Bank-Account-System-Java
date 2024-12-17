package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commandUtils.Command;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.user.Account;
import org.poo.user.Card;

import java.util.ArrayList;

public class DeleteCardCommand extends Command {
    private String email;
    private String cardNumber;
    private int timestamp;
    private ArrayList<User> users;
    private ValidatorContext context;
    ObjectMapper objectMapper = new ObjectMapper();

    public void setEmailCommand(String email) {
        this.email = email;
    }

    public void setCardNumberCommand(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setTimestampCommand(int timestamp) {
        this.timestamp = timestamp;
    }

    public void setUsersCommand(ArrayList<User> users) {
        this.users = users;
    }

    public void setContextCommand(ValidatorContext context) {
        this.context = context;
    }

    @Override
    public void execute() {
        for (User user : users) {
            if(user.getAccounts() == null) {
                continue;
            }
            if(user.getEmail().equals(this.email)) {
                for (Account account : user.getAccounts()) {
                    if (account.getCards() == null) {
                        continue;
                    }
                    if (account.getCards().get(account.getIBAN()) == null) {
                        continue;
                    }
                    for(Card card : account.getCards().get(account.getIBAN())) {
                        if(card.getCardNumber().equals(this.cardNumber)) {
                            account.getCards().get(account.getIBAN()).remove(card);
                            ObjectNode transaction = objectMapper.createObjectNode();
                            transaction.put("timestamp", timestamp);
                            transaction.put("description", "The card has been destroyed");
                            transaction.put("cardHolder", email);
                            transaction.put("card", card.getCardNumber());
                            transaction.put("account", account.getIBAN());
                            user.addTransaction(transaction);
                            break;
                        }
                    }
                }
            }
        }
    }
}
