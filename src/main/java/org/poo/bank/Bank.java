package org.poo.bank;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.commandUtils.CommandFactory;
import org.poo.commands.PrintTransactionsCommand;
import org.poo.fileio.*;

import java.util.ArrayList;

import org.poo.inputClasses.Commerciant;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;
import org.poo.commandUtils.CommandInvoker;

@Data
public class Bank {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Exchange> exchangeRates = new ArrayList<>();
    private ArrayList<CommandInput> commands = new ArrayList<>();
    private ArrayList<Commerciant> commerciants = new ArrayList<>();


    public Bank(ObjectInput inputData) {
        for(UserInput user : inputData.getUsers()) {
            this.users.add(new User(user));
        }
        for(ExchangeInput exchange : inputData.getExchangeRates()) {
            this.exchangeRates.add(new Exchange(exchange));
        }
        for(CommandInput command : inputData.getCommands()) {
            this.commands.add(command);
        }

    }

    public void executeCommands(ArrayNode output) {
        for(CommandInput command : commands) {
            System.out.println(command.getCommand());
            System.out.println(" ");
            CommandInvoker commandInvoker = new CommandInvoker();
            Command commandToExecute = CommandFactory.createCommand(command.getCommand(), command, users, exchangeRates, commerciants, output);
            if(commandToExecute != null)
                commandInvoker.executeCommand(commandToExecute);
        }
    }
}
