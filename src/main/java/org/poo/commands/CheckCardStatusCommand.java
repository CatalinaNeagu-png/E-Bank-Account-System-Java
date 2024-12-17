package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commandUtils.Command;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.user.Account;
import org.poo.user.Card;

import java.util.ArrayList;

public class CheckCardStatusCommand extends Command {
    private String cardNumber;
    private int timestamp;
    private ArrayList<User> users;
    private ValidatorContext context;
    ObjectMapper objectMapper = new ObjectMapper();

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
        for(User user : users) {
            if(user.getAccounts() != null) {
                for(Account account : user.getAccounts()) {
                    if(account.getCards() != null) {
                        for(Card card : account.getCards().get(account.getIBAN())) {
                            if(card.getCardNumber().equals(this.cardNumber)) {
                                if(account.getBalance() < account.getMinimumBalance()) {
                                    System.out.println("You have reached the minimum amount of funds, the card will be frozen");
                                    card.setStatus("frozen");
                                    ObjectNode transaction = objectMapper.createObjectNode();
                                    transaction.put("timestamp", timestamp);
                                    transaction.put("description", "You have reached the minimum amount of funds, the card will be frozen");
                                    user.addTransaction(transaction);
                                }

                            }
                        }
                    }
                }
            }
        }
    }
}
