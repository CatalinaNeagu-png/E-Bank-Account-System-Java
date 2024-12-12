package org.poo.exceptions;

import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;

@Data
public class ValidatorContext {
    private InputValidator validator;

    public ValidatorContext(InputValidator validator) {
        this.validator = validator;
    }

    public void validate(Command command, User user, ArrayNode output) {
        validator.validate(command, user, output);
    }
}
