package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commandUtils.Command;
import org.poo.exceptions.AccountDeleted;
import org.poo.exceptions.AccountNotDeleted;
import org.poo.exceptions.CardNotFound;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.user.Account;
import org.poo.user.Card;

import java.util.ArrayList;

public class DeleteAccountCommand extends Command {
    private String account;
    private int timestamp;
    private ArrayNode output;
    private ArrayList<User> users;
    private ValidatorContext context;

    public void setUsersCommand(ArrayList<User> users) {
        this.users = users;
    }

    public void setAccountCommand(String account) {
        this.account = account;
    }

    public void setTimestampCommand(int timestamp) {
        this.timestamp = timestamp;
    }

    public void setOutputCommand(ArrayNode output) {
        this.output = output;
    }

    public void setContextCommand(ValidatorContext context) {
        this.context = context;
    }

    @Override
    public void execute() {
        for(User user : users) {
            if(user.getAccounts() != null) {
                for(Account account : user.getAccounts()) {
                    if(account.getIBAN().equals(this.account)) {
                        if(account.getBalance() == 0) {
                            user.getAccounts().remove(account);
                            this.setTimestamp(timestamp);
                            context.setValidator(new AccountDeleted());
                            context.validate(this, null, output, null, null);
                            return;
                        }
                    }
                }
            }
        }
        this.setTimestamp(timestamp);
        context.setValidator(new AccountNotDeleted());
        context.validate(this, null, output, null, null);
    }
}
