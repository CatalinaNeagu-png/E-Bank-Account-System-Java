package org.poo.exceptions;

import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;

@Data
public final class ValidatorContext {
    private InputValidator validator;

    public ValidatorContext(final InputValidator validator) {
        this.validator = validator;
    }

    /**
     * Validate the command.
     * @param command the command to be validated
     * @param user the user
     * @param output the output
     * @param account the account
     * @param convertedAmount the converted amount
     */
    public void validate(final Command command, final User user,
                         final ArrayNode output, final Account account,
                         final double[] convertedAmount) {
        validator.validate(command, user, output, account, convertedAmount);
    }
}
