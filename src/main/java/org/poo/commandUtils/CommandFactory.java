package org.poo.commandUtils;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.fileio.CommandInput;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;

import java.util.ArrayList;

public class CommandFactory {

    /**
     * Create a command based on the input
     * @param command the command to be executed
     * @param input the input for the command
     * @param users the list of users
     * @param exchangeRates the list of exchange rates
     * @param output the output of the command
     * @return the command to be executed
     */
    public static Command createCommand(final String command,
                                        final CommandInput input,
                                        final ArrayList<User> users,
                                        final ArrayList<Exchange> exchangeRates,
                                        final ArrayNode output) {
        switch (command) {
            case "addAccount":
                return new CommandBuilder(input.getTimestamp(), command)
                        .accountType(input.getAccountType())
                        .currency(input.getCurrency())
                        .email(input.getEmail())
                        .interestRate(input.getInterestRate())
                        .users(users)
                        .build();

            case "printUsers":
                return new CommandBuilder(input.getTimestamp(), command)
                        .output(output)
                        .users(users)
                        .build();

            case "createCard", "createOneTimeCard":
                return new CommandBuilder(input.getTimestamp(), command)
                        .email(input.getEmail())
                        .account(input.getAccount())
                        .users(users)
                        .build();

            case "addFunds", "setMinimumBalance":
                return new CommandBuilder(input.getTimestamp(), command)
                        .account(input.getAccount())
                        .amount(input.getAmount())
                        .users(users)
                        .build();

            case "deleteAccount", "addInterest":
                return new CommandBuilder(input.getTimestamp(), command)
                        .account(input.getAccount())
                        .output(output)
                        .users(users)
                        .build();

            case "deleteCard":
                return new CommandBuilder(input.getTimestamp(), command)
                        .email(input.getEmail())
                        .cardNumber(input.getCardNumber())
                        .users(users)
                        .build();

            case "payOnline":
                return new CommandBuilder(input.getTimestamp(), command)
                        .email(input.getEmail())
                        .currency(input.getCurrency())
                        .amount(input.getAmount())
                        .description(input.getDescription())
                        .cardNumber(input.getCardNumber())
                        .commerciant(input.getCommerciant())
                        .users(users)
                        .exchangeRates(exchangeRates)
                        .output(output)
                        .build();

            case "sendMoney":
                return new CommandBuilder(input.getTimestamp(), command)
                        .email(input.getEmail())
                        .account(input.getAccount())
                        .receiver(input.getReceiver())
                        .amount(input.getAmount())
                        .description(input.getDescription())
                        .users(users)
                        .exchangeRates(exchangeRates)
                        .output(output)
                        .build();

            case "printTransactions":
                return new CommandBuilder(input.getTimestamp(), command)
                        .output(output)
                        .email(input.getEmail())
                        .users(users)
                        .build();

            case "checkCardStatus":
                return new CommandBuilder(input.getTimestamp(), command)
                        .cardNumber(input.getCardNumber())
                        .timestamp(input.getTimestamp())
                        .users(users)
                        .output(output)
                        .build();

            case "setAlias":
                return new CommandBuilder(input.getTimestamp(), command)
                        .email(input.getEmail())
                        .account(input.getAccount())
                        .alias(input.getAlias())
                        .users(users)
                        .build();

            case "changeInterestRate":
                return new CommandBuilder(input.getTimestamp(), command)
                        .account(input.getAccount())
                        .output(output)
                        .interestRate(input.getInterestRate())
                        .users(users)
                        .build();

            case "splitPayment":
                return new CommandBuilder(input.getTimestamp(), command)
                        .accounts(input.getAccounts())
                        .currency(input.getCurrency())
                        .amount(input.getAmount())
                        .users(users)
                        .exchangeRates(exchangeRates)
                        .output(output)
                        .build();

            case "report", "spendingsReport":
                return new CommandBuilder(input.getTimestamp(), command)
                        .output(output)
                        .startTimestamp(input.getStartTimestamp())
                        .endTimestamp(input.getEndTimestamp())
                        .account(input.getAccount())
                        .users(users)
                        .build();
            default:
                return null;
        }
    }
}
