package org.poo.exceptions;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

public final class AccountNotDeleted implements InputValidator {

    @Override
    public void validate(final Command command, final User user,
                         final ArrayNode output, final Account account,
                         final double[] convertedAmount) {
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode result = objectMapper.createObjectNode();

        result.put("command", "deleteAccount");

        ObjectNode outputNode = objectMapper.createObjectNode();
        outputNode.put("error", "Account couldn't be deleted - "
                + "see org.poo.transactions for details");
        outputNode.put("timestamp", command.getTimestamp());

        result.set("output", outputNode);
        result.put("timestamp", command.getTimestamp());

        output.add(result);
    }
}
