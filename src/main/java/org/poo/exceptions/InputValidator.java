package org.poo.exceptions;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;

public interface InputValidator {
    void validate(Command command, User user, ArrayNode output);
}
