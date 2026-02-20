package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;
import org.poo.commandUtils.Command;

import java.util.ArrayList;

@Data
public final class AddAccountCommand extends Command {
    private String email;
    private String currency;
    private String accountType;
    private int timestamp;
    private double interestRate;
    private ArrayList<User> users;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                if (user.getAccounts() == null) {
                    user.setAccounts(new ArrayList<>());
                }
                Account account;
                if (accountType.equals("classic")) {
                    account = new Account(email, currency, accountType,
                            org.poo.utils.Utils.generateIBAN(), timestamp);
                } else {
                    account = new Account(email, currency, accountType,
                            org.poo.utils.Utils.generateIBAN(), timestamp, interestRate);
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
