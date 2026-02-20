package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.NotSavingsAccount;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

import java.util.ArrayList;

@Data
public final class ChangeInterestRateCommand extends Command {
    private String account;
    private ArrayNode output;
    private String command;
    private int timestamp;
    private double interestRate;
    private ArrayList<User> users;
    private ValidatorContext context;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getAccounts() == null) {
                continue;
            }
            for (Account acc : user.getAccounts()) {
                if (acc.getIBAN().equals(account)) {
                    if (acc.getAccountType().equals("savings")) {
                        acc.setInterestRate(interestRate);
                        ObjectNode transaction = objectMapper.createObjectNode();
                        transaction.put("timestamp", timestamp);
                        transaction.put("description", "Interest rate of the account changed to "
                                + interestRate);
                        user.addTransaction(transaction);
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
