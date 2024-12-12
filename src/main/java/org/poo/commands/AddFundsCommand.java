package org.poo.commands;

import org.poo.commandUtils.Command;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.user.Account;

import java.util.ArrayList;

public class AddFundsCommand extends Command {
    private String account;
    private double amount;
    private ArrayList<User> users;
    private ValidatorContext context;

    public void setAccountCommand(String account) {
        this.account = account;
    }

    public void setAmountCommand(double amount) {
        this.amount = amount;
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
                    if(account.getIBAN().equals(this.account)) {
                        System.out.println("Adding funds to account " + this.account + "  Balance : " + account.getBalance() +  "   with amount " + this.amount);
                        account.setBalance(account.getBalance() + amount);
                        return;
                    }
                }
            }
        }
    }
}
