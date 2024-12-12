package org.poo.commandUtils;

import lombok.Data;

@Data
public class CommandInvoker {
    private Command command;

    public CommandInvoker() { }

    public void executeCommand(Command command) {
        command.execute();
    }
}
