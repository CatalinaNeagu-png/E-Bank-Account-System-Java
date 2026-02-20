package org.poo.commands;

import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

import java.util.ArrayList;

@Data
public final class AddFundsCommand extends Command {
    private String account;
    private double amount;
    private ArrayList<User> users;

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getAccounts() != null) {
                for (Account acc : user.getAccounts()) {
                    if (acc.getIBAN().equals(account)) {
                        acc.setBalance(acc.getBalance() + amount);
                        return;
                    }
                }
            }
        }
    }
}
