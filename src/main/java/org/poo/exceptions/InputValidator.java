package org.poo.exceptions;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

public interface InputValidator {

    /**
     * Validate the input
     * @param command the command to validate
     * @param user the user
     * @param output the output
     * @param account the account
     * @param convertedAmount the converted amount
     */
    void validate(Command command, User user,
                  ArrayNode output, Account account,
                  double[] convertedAmount);
}
