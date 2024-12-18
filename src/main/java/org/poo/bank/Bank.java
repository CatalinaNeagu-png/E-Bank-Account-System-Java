package org.poo.bank;

import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.commandUtils.CommandFactory;
import org.poo.fileio.*;

import java.util.ArrayList;

import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;
import org.poo.commandUtils.CommandInvoker;

@Data
public final class Bank {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Exchange> exchangeRates = new ArrayList<>();
    private ArrayList<CommandInput> commands = new ArrayList<>();


    public Bank(final ObjectInput inputData) {
        for (UserInput user : inputData.getUsers()) {
            this.users.add(new User(user));
        }
        for (ExchangeInput exchange : inputData.getExchangeRates()) {
            this.exchangeRates.add(new Exchange(exchange));
        }
        for (CommandInput command : inputData.getCommands()) {
            this.commands.add(command);
        }

    }

    /**
     * Executes the commands from the input file
     *
     * @param output the output file
     */
    public void executeCommands(final ArrayNode output) {
        for (CommandInput command : commands) {
            CommandInvoker commandInvoker = new CommandInvoker();
            Command commandToExecute = CommandFactory.createCommand(command.getCommand(),
                    command, users, exchangeRates, output);
            if (commandToExecute != null) {
                commandInvoker.executeCommand(commandToExecute);
            }
        }
    }
}
