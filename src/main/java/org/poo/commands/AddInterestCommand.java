package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.NotSavingsAccount;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

import java.util.ArrayList;

@Data
public final class AddInterestCommand extends Command {
    private String account;
    private ArrayNode output;
    private String command;
    private int timestamp;
    private ArrayList<User> users;
    private ValidatorContext context;

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getAccounts() == null) {
                continue;
            }
            for (Account acc : user.getAccounts()) {
                if (acc.getIBAN().equals(account)) {
                    if (acc.getAccountType().equals("savings")) {
                        acc.setBalance(acc.getBalance() + acc.getInterestRate());
                        break;
                    } else {
                        this.setTimestamp(timestamp);
                        this.setCommand(command);
                        context.setValidator(new NotSavingsAccount());
                        context.validate(this, null, output, null, null);
                        break;
                    }
                }
            }
        }
    }
}
