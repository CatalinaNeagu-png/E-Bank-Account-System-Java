package org.poo.exceptions;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.user.Account;

public class CardNotFound implements InputValidator {

    @Override
    public void validate(Command command, User user, ArrayNode output, Account account, double[] convertedAmount) {
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode result = objectMapper.createObjectNode();

        result.put("command", "payOnline");

        ObjectNode outputNode = objectMapper.createObjectNode();
        outputNode.put("description", "Card not found");
        outputNode.put("timestamp", command.getTimestamp());

        result.set("output", outputNode);
        result.put("timestamp", command.getTimestamp());

        output.add(result);
    }
}
