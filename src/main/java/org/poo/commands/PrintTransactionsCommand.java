package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;

import java.util.ArrayList;

public class PrintTransactionsCommand extends Command {
    private ArrayNode output;
    private int timestamp;
    private String email;
    private ArrayList<User> users;
    ObjectMapper objectMapper = new ObjectMapper();

    public void setOutputCommand(ArrayNode output) {
        this.output = output;
    }

    public void setTimestampCommand(int timestamp) {
        this.timestamp = timestamp;
    }

    public void setEmailCommand(String email) {
        this.email = email;
    }

    public void setUsersCommand(ArrayList<User> users) {
        this.users = users;
    }

    @Override
    public void execute() {
        for(User user : users) {
            if(user.getEmail().equals(email)) {
                ArrayNode filteredOutput = objectMapper.createArrayNode();

                for (int i = 0; i < user.getOutputArray().size(); i++) {
                    ObjectNode transaction = (ObjectNode) user.getOutputArray().get(i);
                    int transactionTimestamp = transaction.get("timestamp").asInt();

                    if (transactionTimestamp <= timestamp) {
                        filteredOutput.add(transaction);
                    }
                }
                ObjectNode result = objectMapper.createObjectNode();
                result.put("command", "printTransactions");
                result.set("output", filteredOutput);
                result.put("timestamp", timestamp);

                output.add(result);
            }
        }
    }
}
