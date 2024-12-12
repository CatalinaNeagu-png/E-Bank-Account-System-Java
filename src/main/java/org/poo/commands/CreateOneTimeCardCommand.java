package org.poo.commands;

import org.poo.commandUtils.Command;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.user.Account;
import org.poo.user.Card;

import java.util.ArrayList;
import java.util.HashMap;

public class CreateOneTimeCardCommand extends Command {
    private String status;
    private String account;
    private String email;
    private ArrayList<User> users;
    private ValidatorContext context;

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
                card.setOneTime(true);
                for(Account account : user.getAccounts()) {
                    if(account.getIBAN().equals(this.account)) {
                        if(account.getCards() == null) {
                            account.setCards(new HashMap<>());
                            account.getCards().put(account.getIBAN(), new ArrayList<>());
                        }
                        account.getCards().get(account.getIBAN()).add(card);
                    }
                }
                break;
            }
        }
    }
}
