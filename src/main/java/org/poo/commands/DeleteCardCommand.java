package org.poo.commands;

import org.poo.commandUtils.Command;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.user.Account;
import org.poo.user.Card;

import java.util.ArrayList;

public class DeleteCardCommand extends Command {
    private String email;
    private String cardNumber;
    private ArrayList<User> users;
    private ValidatorContext context;

    public void setEmailCommand(String email) {
        this.email = email;
    }

    public void setCardNumberCommand(String cardNumber) {
        this.cardNumber = cardNumber;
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
                            break;
                        }
                    }
                }
            }
        }
    }
}
