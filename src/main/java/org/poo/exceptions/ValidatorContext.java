package org.poo.exceptions;

import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.user.Account;

@Data
public class ValidatorContext {
    private InputValidator validator;

    public ValidatorContext(InputValidator validator) {
        this.validator = validator;
    }

    public void validate(Command command, User user, ArrayNode output, Account account, double[] convertedAmount) {
        validator.validate(command, user, output, account, convertedAmount);
    }
}
