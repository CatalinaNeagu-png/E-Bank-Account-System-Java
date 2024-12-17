package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.user.Account;
import org.poo.commandUtils.Command;

import java.util.ArrayList;

public class AddAccountCommand extends Command {
    private String email;
    private String currency;
    private String accountType;
    private int timestamp;
    private double interestRate;
    private ArrayList<User> users;
    private ValidatorContext context;
    ObjectMapper objectMapper = new ObjectMapper();

    public void setEmailCommand(String email) {
        this.email = email;
    }

    public void setCurrencyCommand(String currency) {
        this.currency = currency;
    }

    public void setAccountTypeCommand(String accountType) {
        this.accountType = accountType;
    }

    public void setTimestampCommand(int timestamp) {
        this.timestamp = timestamp;
    }

    public void setInterestRateCommand(double interestRate) {
        this.interestRate = interestRate;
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
            if(user.getEmail().equals(email)) {
                if(user.getAccounts() == null) {
                    user.setAccounts(new ArrayList<>());
                }
                Account account;
                if(accountType.equals("classic")) {
                    account = new Account(email, currency, accountType, org.poo.utils.Utils.generateIBAN(), timestamp);
                } else {
                    account = new Account(email, currency, accountType, org.poo.utils.Utils.generateIBAN(), timestamp, interestRate);
                }
                user.getAccounts().add(account);
                ObjectNode transaction = objectMapper.createObjectNode();
                transaction.put("timestamp", timestamp);
                transaction.put("description", "New account created");
                user.addTransaction(transaction);
                return;
            }
        }
    }
}
