package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.AccountNotFound;
import org.poo.exceptions.NotSavingsAccountSpendingsReport;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;
import org.poo.userUtils.Transaction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Data
public final class SpendingsReportCommand extends Command {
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
        boolean found = false;
        for (User user : users) {
            if (user.getAccounts() == null) {
                continue;
            }

            for (Account acc : user.getAccounts()) {
                if (acc.getIBAN().equals(account)) {
                    if (acc.getAccountType().equals("savings")) {
                        this.setTimestamp(timestamp);
                        this.setCommand(command);
                        context.setValidator(new NotSavingsAccountSpendingsReport());
                        context.validate(this, null, output, null, null);
                        return;
                    }
                    found = true;
                    ArrayNode filteredOutput = objectMapper.createArrayNode();
                    HashMap<String, Double> totals = new HashMap<>();

                    if (acc.getTransactions() != null) {
                        for (Transaction trans : acc.getTransactions()) {
                            int transactionTimestamp = trans.getTimestamp();
                            String description = trans.getType();

                            if (transactionTimestamp <= endTimestamp
                                    && transactionTimestamp >= startTimestamp
                                    && "Card payment".equals(description)) {

                                ObjectNode transactionNode = objectMapper.createObjectNode();
                                transactionNode.put("commerciant", trans.getCommerciant());
                                transactionNode.put("amount", trans.getAmount());
                                transactionNode.put("description", description);
                                transactionNode.put("timestamp", transactionTimestamp);
                                filteredOutput.add(transactionNode);

                                String merchant = trans.getCommerciant();
                                double amount = trans.getAmount();
                                totals.put(merchant, totals.getOrDefault(merchant, 0.0) + amount);
                            }
                        }
                    }

                    ArrayNode commerciantArray = objectMapper.createArrayNode();
                    totals.entrySet()
                            .stream()
                            .sorted(Map.Entry.comparingByKey())
                            .forEach(entry -> {
                                ObjectNode commerciant = objectMapper.createObjectNode();
                                commerciant.put("commerciant", entry.getKey());
                                commerciant.put("total", entry.getValue());
                                commerciantArray.add(commerciant);
                            });

                    ObjectNode outputObject = objectMapper.createObjectNode();
                    outputObject.put("balance", acc.getBalance());
                    outputObject.put("currency", acc.getCurrency());
                    outputObject.put("IBAN", acc.getIBAN());
                    outputObject.set("transactions", filteredOutput);
                    outputObject.set("commerciants", commerciantArray);

                    ObjectNode result = objectMapper.createObjectNode();
                    result.put("command", "spendingsReport");
                    result.set("output", outputObject);
                    result.put("timestamp", timestamp);

                    output.add(result);
                }
            }
        }
        if (!found) {
            this.setTimestamp(timestamp);
            this.setCommand(command);
            context.setValidator(new AccountNotFound());
            context.validate(this, null, output, null, null);
        }
    }
}
