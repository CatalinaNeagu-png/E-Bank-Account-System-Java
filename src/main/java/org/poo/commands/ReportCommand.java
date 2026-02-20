package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.AccountNotFound;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

import java.util.ArrayList;
import java.util.HashSet;

@Data
public final class ReportCommand extends Command {
    private ArrayNode output;
    private String command;
    private int startTimestamp;
    private int endTimestamp;
    private int timestamp;
    private String account;
    private ArrayList<User> users;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private ValidatorContext context;

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getAccounts() == null) {
                continue;
            }
            for (Account acc : user.getAccounts()) {
                if (acc.getIBAN().equals(account)) {
                    ArrayNode filteredOutput = objectMapper.createArrayNode();
                    HashSet<Integer> addedTransactions = new HashSet<>();

                    for (int i = 0; i < user.getTransactionArray().size(); i++) {
                        ObjectNode report = (ObjectNode) user.getTransactionArray().get(i);
                        int transactionTimestamp = report.get("timestamp").asInt();

                        if (transactionTimestamp <= endTimestamp
                                && transactionTimestamp >= startTimestamp) {
                            if (report.has("account")) {
                                if (report.get("account").asText().equals(account)) {
                                    if (!addedTransactions.contains(transactionTimestamp)) {
                                        filteredOutput.add(report);
                                        addedTransactions.add(transactionTimestamp);
                                    }
                                }
                            } else {
                                if (!addedTransactions.contains(transactionTimestamp)) {
                                    filteredOutput.add(report);
                                    addedTransactions.add(transactionTimestamp);
                                }
                            }
                        }
                    }
                    ObjectNode outputObject = objectMapper.createObjectNode();
                    outputObject.put("balance", acc.getBalance());
                    outputObject.put("currency", acc.getCurrency());
                    outputObject.put("IBAN", acc.getIBAN());
                    outputObject.set("transactions", filteredOutput);

                    ObjectNode result = objectMapper.createObjectNode();
                    result.put("command", "report");
                    result.set("output", outputObject);
                    result.put("timestamp", timestamp);

                    output.add(result);

                    return;
                }
            }
        }
        this.setTimestamp(timestamp);
        this.setCommand(command);
        context.setValidator(new AccountNotFound());
        context.validate(this, null, output, null, null);
    }
}
