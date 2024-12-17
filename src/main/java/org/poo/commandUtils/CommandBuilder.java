package org.poo.commandUtils;

import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.Data;
import org.poo.commands.*;
import org.poo.exceptions.CardNotFound;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.Commerciant;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;

import java.util.ArrayList;
import java.util.List;

@Data
public class CommandBuilder {
    private String command;
    private String email;
    private String account;
    private String currency;
    private double amount;
    private double minBalance;
    private String target;
    private String description;
    private String cardNumber;
    private String commerciant;
    private int timestamp;
    private int startTimestamp;
    private int endTimestamp;
    private String receiver;
    private String alias;
    private String accountType;
    private double interestRate;
    private List<String> accounts;
    ArrayNode output;
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Exchange> exchangeRates = new ArrayList<>();
    private ArrayList<Commerciant> commerciants = new ArrayList<>();
    private ValidatorContext context;
    private PrintTransactionsCommand printTransactionsCommand;

    public CommandBuilder(int timestamp, String command) {
        this.timestamp = timestamp;
        this.command = command;
        this.context = new ValidatorContext(new CardNotFound());
    }

    public CommandBuilder command(String command) {
        this.command = command;
        return this;
    }

    public CommandBuilder email(String email) {
        this.email = email;
        return this;
    }

    public CommandBuilder context(ValidatorContext context) {
        this.context = context;
        return this;
    }

    public CommandBuilder account(String account) {
        this.account = account;
        return this;
    }

    public CommandBuilder currency(String currency) {
        this.currency = currency;
        return this;
    }

    public CommandBuilder amount(double amount) {
        this.amount = amount;
        return this;
    }

    public CommandBuilder minBalance(double minBalance) {
        this.minBalance = minBalance;
        return this;
    }

    public CommandBuilder target(String target) {
        this.target = target;
        return this;
    }

    public CommandBuilder description(String description) {
        this.description = description;
        return this;
    }

    public CommandBuilder cardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
        return this;
    }

    public CommandBuilder commerciant(String commerciant) {
        this.commerciant = commerciant;
        return this;
    }

    public CommandBuilder timestamp(int timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public CommandBuilder startTimestamp(int startTimestamp) {
        this.startTimestamp = startTimestamp;
        return this;
    }

    public CommandBuilder endTimestamp(int endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public CommandBuilder receiver(String receiver) {
        this.receiver = receiver;
        return this;
    }

    public CommandBuilder alias(String alias) {
        this.alias = alias;
        return this;
    }

    public CommandBuilder accountType(String accountType) {
        this.accountType = accountType;
        return this;
    }

    public CommandBuilder interestRate(double interestRate) {
        this.interestRate = interestRate;
        return this;
    }

    public CommandBuilder accounts(List<String> accounts) {
        this.accounts = accounts;
        return this;
    }

    public CommandBuilder output(ArrayNode output) {
        this.output = output;
        return this;
    }

    public CommandBuilder users(ArrayList<User> users) {
        this.users = users;
        return this;
    }

    public CommandBuilder exchangeRates(ArrayList<Exchange> exchangeRates) {
        this.exchangeRates = exchangeRates;
        return this;
    }

    public CommandBuilder commerciants(ArrayList<Commerciant> commerciants) {
        this.commerciants = commerciants;
        return this;
    }

    public CommandBuilder printTransactionsCommand(PrintTransactionsCommand printTransactionsCommand) {
        this.printTransactionsCommand = printTransactionsCommand;
        return this;
    }

    public Command build() {
        switch (command) {
            case "addAccount":
                AddAccountCommand addAccountCommand = new AddAccountCommand();
                addAccountCommand.setEmailCommand(email);
                addAccountCommand.setCurrencyCommand(currency);
                addAccountCommand.setAccountTypeCommand(accountType);
                addAccountCommand.setTimestampCommand(timestamp);
                addAccountCommand.setInterestRateCommand(interestRate);
                addAccountCommand.setUsersCommand(users);
                addAccountCommand.setContextCommand(context);
                return addAccountCommand;

            case "printUsers":
                PrintUsersCommand printUsersCommand = new PrintUsersCommand();
                printUsersCommand.setUsers(users);
                printUsersCommand.setTimestamp(timestamp);
                printUsersCommand.setOutput(output);
                printUsersCommand.setContext(context);
                return printUsersCommand;

            case "createCard":
                CreateCardCommand createCardCommand = new CreateCardCommand();
                createCardCommand.setStatusCommand("active");
                createCardCommand.setUsersCommand(users);
                createCardCommand.setAccountCommand(account);
                createCardCommand.setEmailCommand(email);
                createCardCommand.setTimestampCommand(timestamp);
                createCardCommand.setContextCommand(context);
                return createCardCommand;

            case "createOneTimeCard":
                CreateOneTimeCardCommand createOneTimeCardCommand = new CreateOneTimeCardCommand();
                createOneTimeCardCommand.setStatusCommand("active");
                createOneTimeCardCommand.setUsersCommand(users);
                createOneTimeCardCommand.setAccountCommand(account);
                createOneTimeCardCommand.setEmailCommand(email);
                createOneTimeCardCommand.setContextCommand(context);
                return createOneTimeCardCommand;

            case "addFunds":
                AddFundsCommand addFundsCommand = new AddFundsCommand();
                addFundsCommand.setAccountCommand(account);
                addFundsCommand.setAmountCommand(amount);
                addFundsCommand.setUsersCommand(users);
                addFundsCommand.setContextCommand(context);
                return addFundsCommand;

            case "deleteAccount":
                DeleteAccountCommand deleteAccountCommand = new DeleteAccountCommand();
                deleteAccountCommand.setAccountCommand(account);
                deleteAccountCommand.setTimestampCommand(timestamp);
                deleteAccountCommand.setOutputCommand(output);
                deleteAccountCommand.setUsersCommand(users);
                deleteAccountCommand.setContextCommand(context);
                return deleteAccountCommand;

            case "deleteCard":
                DeleteCardCommand deleteCardCommand = new DeleteCardCommand();
                deleteCardCommand.setEmailCommand(email);
                deleteCardCommand.setCardNumberCommand(cardNumber);
                deleteCardCommand.setTimestampCommand(timestamp);
                deleteCardCommand.setUsersCommand(users);
                deleteCardCommand.setContextCommand(context);
                return deleteCardCommand;

            case "payOnline":
                PayOnlineCommand payOnlineCommand = new PayOnlineCommand();
                payOnlineCommand.setEmailCommand(email);
                payOnlineCommand.setCurrencyCommand(currency);
                payOnlineCommand.setAmountCommand(amount);
                payOnlineCommand.setDescriptionCommand(description);
                payOnlineCommand.setCardNumberCommand(cardNumber);
                payOnlineCommand.setCommerciantCommand(commerciant);
                payOnlineCommand.setTimestampCommand(timestamp);
                payOnlineCommand.setUsersCommand(users);
                payOnlineCommand.setExchangeRatesCommand(exchangeRates);
                payOnlineCommand.setContextCommand(context);
                payOnlineCommand.setOutputCommand(output);
                return payOnlineCommand;

            case "sendMoney":
                SendMoneyCommand sendMoneyCommand = new SendMoneyCommand();
                sendMoneyCommand.setEmailCommand(email);
                sendMoneyCommand.setAccountFromCommand(account);
                sendMoneyCommand.setAccountToCommand(receiver);
                sendMoneyCommand.setAmountCommand(amount);
                sendMoneyCommand.setDescriptionCommand(description);
                sendMoneyCommand.setTimestampCommand(timestamp);
                sendMoneyCommand.setUsersCommand(users);
                sendMoneyCommand.setExchangeRatesCommand(exchangeRates);
                sendMoneyCommand.setContextCommand(context);
                sendMoneyCommand.setOutputCommand(output);
                return sendMoneyCommand;

            case "printTransactions":
                PrintTransactionsCommand printTransactionsCommand = new PrintTransactionsCommand();
                printTransactionsCommand.setOutputCommand(output);
                printTransactionsCommand.setEmailCommand(email);
                printTransactionsCommand.setUsersCommand(users);
                printTransactionsCommand.setTimestampCommand(timestamp);
                return printTransactionsCommand;

            case "setMinimumBalance":
                SetMinimumBalanceCommand setMinimumBalanceCommand = new SetMinimumBalanceCommand();
                setMinimumBalanceCommand.setAccountCommand(account);
                setMinimumBalanceCommand.setAmountCommand(minBalance);
                setMinimumBalanceCommand.setUsersCommand(users);
                setMinimumBalanceCommand.setContextCommand(context);
                return setMinimumBalanceCommand;

            case "checkCardStatus":
                CheckCardStatusCommand checkCardStatusCommand = new CheckCardStatusCommand();
                checkCardStatusCommand.setCardNumberCommand(cardNumber);
                checkCardStatusCommand.setTimestampCommand(timestamp);
                checkCardStatusCommand.setUsersCommand(users);
                checkCardStatusCommand.setContextCommand(context);
                return checkCardStatusCommand;

            default:
                return null;
        }

    }
}
