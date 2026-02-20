package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.AccountDeleted;
import org.poo.exceptions.AccountNotDeleted;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

import java.util.ArrayList;

@Data
public final class DeleteAccountCommand extends Command {
    private String account;
    private int timestamp;
    private ArrayNode output;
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
                    if (acc.getBalance() == 0) {
                        user.getAccounts().remove(acc);
                        this.setTimestamp(timestamp);
                        context.setValidator(new AccountDeleted());
                        context.validate(this, null, output, null, null);
                        return;
                    } else {
                        ObjectNode transaction = objectMapper.createObjectNode();
                        transaction.put("timestamp", timestamp);
                        transaction.put("description", "Account couldn't be deleted -"
                                + " there are funds remaining");
                        user.addTransaction(transaction);
                    }
                }
            }
        }
        this.setTimestamp(timestamp);
        context.setValidator(new AccountNotDeleted());
        context.validate(this, null, output, null, null);
    }
}
