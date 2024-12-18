package org.poo.commandUtils;

import lombok.Data;

@Data
public final class CommandInvoker {
    private Command command;

    public CommandInvoker() { }

    /**
     * Execute the command
     */
    public void executeCommand(final Command commandToExecute) {
        commandToExecute.execute();
    }
}
