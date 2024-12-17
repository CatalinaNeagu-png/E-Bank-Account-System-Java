package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commandUtils.Command;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.user.Account;
import org.poo.user.Card;

import java.util.ArrayList;
import java.util.HashMap;

public class CreateCardCommand extends Command {
    private String status;
    private String account;
    private String email;
    private int timestamp;
    private ArrayList<User> users;
    private ValidatorContext context;
    ObjectMapper objectMapper = new ObjectMapper();

    public void setStatusCommand(String status) {
        this.status = status;
    }

    public void setUsersCommand(ArrayList<User> users) {
        this.users = users;
    }

    public void setAccountCommand(String account) {
        this.account = account;
    }

    public void setEmailCommand(String email) {
        this.email = email;
    }

    public void setTimestampCommand(int timestamp) {
        this.timestamp = timestamp;
    }

    public void setContextCommand(ValidatorContext context) {
        this.context = context;
    }

    @Override
    public void execute() {
        for(User user : users) {
            if(user.getAccounts() == null) {
                continue;
            }
            if(user.getEmail().equals(email)) {
                Card card = new Card(org.poo.utils.Utils.generateCardNumber(), status, account);
                for(Account acc : user.getAccounts()) {
                    if(acc.getIBAN().equals(account)) {
                        if(acc.getCards() == null) {
                            acc.setCards(new HashMap<>());
                            acc.getCards().put(acc.getIBAN(), new ArrayList<>());
                        }
                        acc.getCards().get(acc.getIBAN()).add(card);
                        ObjectNode transaction = objectMapper.createObjectNode();
                        transaction.put("timestamp", timestamp);
                        transaction.put("description", "New card created");
                        transaction.put("cardHolder", email);
                        transaction.put("card", card.getCardNumber());
                        transaction.put("account", account);
                        user.addTransaction(transaction);
                    }
                }
                break;
            }
        }
    }
}
