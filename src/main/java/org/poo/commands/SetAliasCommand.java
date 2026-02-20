package org.poo.commands;

import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

import java.util.ArrayList;

@Data
public final class SetAliasCommand extends Command {
    private String email;
    private String account;
    private String alias;
    private ArrayList<User> users;

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getAccounts() == null) {
                continue;
            }
            if (user.getEmail().equals(email)) {
                for (Account acc : user.getAccounts()) {
                    if (acc.getIBAN().equals(account)) {
                        acc.setAlias(alias);
                    }
                }
            }
        }
    }
}
