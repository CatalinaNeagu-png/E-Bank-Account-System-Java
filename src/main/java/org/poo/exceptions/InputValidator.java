package org.poo.exceptions;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.user.Account;

public interface InputValidator {
    void validate(Command command, User user, ArrayNode output, Account account, double[] convertedAmount);
}
