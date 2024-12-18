package org.poo.commandUtils;

import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.Data;
import org.poo.commands.*;
import org.poo.exceptions.CardNotFound;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;

import java.util.ArrayList;
import java.util.List;

@Data
public final class CommandBuilder {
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
    private ArrayNode output;
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Exchange> exchangeRates = new ArrayList<>();
    private ValidatorContext context;

    public CommandBuilder(final int timestamp, final String command) {
        this.timestamp = timestamp;
        this.command = command;
        this.context = new ValidatorContext(new CardNotFound());
    }

    /**
     * @param commandBuilder the command
     * @return the command
     */
    public CommandBuilder command(final String commandBuilder) {
        this.command = commandBuilder;
        return this;
    }

    /**
     * @param emailBuilder the email
     * @return the email
     */
    public CommandBuilder email(final String emailBuilder) {
        this.email = emailBuilder;
        return this;
    }

    /**
     * @param contextBuilder the context
     * @return the context
     */
    public CommandBuilder context(final ValidatorContext contextBuilder) {
        this.context = contextBuilder;
        return this;
    }

    /**
     * @param accountBuilder the account
     * @return the account
     */
    public CommandBuilder account(final String accountBuilder) {
        this.account = accountBuilder;
        return this;
    }

    /**
     * @param currencyBuilder the currency
     * @return the currency
     */
    public CommandBuilder currency(final String currencyBuilder) {
        this.currency = currencyBuilder;
        return this;
    }

    /**
     * @param amountBuilder the amount
     * @return the amount
     */
    public CommandBuilder amount(final double amountBuilder) {
        this.amount = amountBuilder;
        return this;
    }

    /**
     * @param descriptionBuilder the minimum balance
     * @return the description balance
     */
    public CommandBuilder description(final String descriptionBuilder) {
        this.description = descriptionBuilder;
        return this;
    }

    /**
     * @param cardNumberBuilder the card number
     * @return the card number
     */
    public CommandBuilder cardNumber(final String cardNumberBuilder) {
        this.cardNumber = cardNumberBuilder;
        return this;
    }

    /**
     * @param commerciantBuilder the commerciant
     * @return the commerciant
     */
    public CommandBuilder commerciant(final String commerciantBuilder) {
        this.commerciant = commerciantBuilder;
        return this;
    }

    /**
     * @param timestampBuilder the timestamp
     * @return the timestamp
     */
    public CommandBuilder timestamp(final int timestampBuilder) {
        this.timestamp = timestampBuilder;
        return this;
    }

    /**
     * @param startTimestampBuilder the start timestamp
     * @return the start timestamp
     */
    public CommandBuilder startTimestamp(final int startTimestampBuilder) {
        this.startTimestamp = startTimestampBuilder;
        return this;
    }

    /**
     * @param endTimestampBuilder the end timestamp
     * @return the end timestamp
     */
    public CommandBuilder endTimestamp(final int endTimestampBuilder) {
        this.endTimestamp = endTimestampBuilder;
        return this;
    }

    /**
     * @param receiverBuilder the receiver
     * @return the receiver
     */
    public CommandBuilder receiver(final String receiverBuilder) {
        this.receiver = receiverBuilder;
        return this;
    }

    /**
     * @param aliasBuilder the alias
     * @return the alias
     */
    public CommandBuilder alias(final String aliasBuilder) {
        this.alias = aliasBuilder;
        return this;
    }

    /**
     * @param accountTypeBuilder the account type
     * @return the account type
     */
    public CommandBuilder accountType(final String accountTypeBuilder) {
        this.accountType = accountTypeBuilder;
        return this;
    }

    /**
     * @param interestRateBuilder the interest rate
     * @return the interest rate
     */
    public CommandBuilder interestRate(final double interestRateBuilder) {
        this.interestRate = interestRateBuilder;
        return this;
    }

    /**
     * @param accountsBuilder the accounts
     * @return the accounts
     */
    public CommandBuilder accounts(final List<String> accountsBuilder) {
        this.accounts = accountsBuilder;
        return this;
    }

    /**
     * @param outputBuilder the output
     * @return the output
     */
    public CommandBuilder output(final ArrayNode outputBuilder) {
        this.output = outputBuilder;
        return this;
    }

    /**
     * @param usersBuilder the users
     * @return the users
     */
    public CommandBuilder users(final ArrayList<User> usersBuilder) {
        this.users = usersBuilder;
        return this;
    }

    /**
     * @param exchangeRatesBuilder the exchange rates
     * @return the exchange rates
     */
    public CommandBuilder exchangeRates(final ArrayList<Exchange> exchangeRatesBuilder) {
        this.exchangeRates = exchangeRatesBuilder;
        return this;
    }

    /**
     * @return the command
     */
    public Command build() {
        switch (command) {
            case "addAccount":
                AddAccountCommand addAccountCommand = new AddAccountCommand();
                addAccountCommand.setEmail(email);
                addAccountCommand.setCurrency(currency);
                addAccountCommand.setAccountType(accountType);
                addAccountCommand.setTimestamp(timestamp);
                addAccountCommand.setInterestRate(interestRate);
                addAccountCommand.setUsers(users);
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
                createCardCommand.setStatus("active");
                createCardCommand.setUsers(users);
                createCardCommand.setAccount(account);
                createCardCommand.setEmail(email);
                createCardCommand.setTimestamp(timestamp);
                createCardCommand.setContext(context);
                return createCardCommand;

            case "createOneTimeCard":
                CreateOneTimeCardCommand createOneTimeCardCommand = new CreateOneTimeCardCommand();
                createOneTimeCardCommand.setStatus("active");
                createOneTimeCardCommand.setUsers(users);
                createOneTimeCardCommand.setAccount(account);
                createOneTimeCardCommand.setEmail(email);
                createOneTimeCardCommand.setTimestamp(timestamp);
                return createOneTimeCardCommand;

            case "addFunds":
                AddFundsCommand addFundsCommand = new AddFundsCommand();
                addFundsCommand.setAccount(account);
                addFundsCommand.setAmount(amount);
                addFundsCommand.setUsers(users);
                return addFundsCommand;

            case "deleteAccount":
                DeleteAccountCommand deleteAccountCommand = new DeleteAccountCommand();
                deleteAccountCommand.setAccount(account);
                deleteAccountCommand.setTimestamp(timestamp);
                deleteAccountCommand.setOutput(output);
                deleteAccountCommand.setUsers(users);
                deleteAccountCommand.setContext(context);
                return deleteAccountCommand;

            case "deleteCard":
                DeleteCardCommand deleteCardCommand = new DeleteCardCommand();
                deleteCardCommand.setEmail(email);
                deleteCardCommand.setCardNumber(cardNumber);
                deleteCardCommand.setTimestamp(timestamp);
                deleteCardCommand.setUsers(users);
                return deleteCardCommand;

            case "payOnline":
                PayOnlineCommand payOnlineCommand = new PayOnlineCommand();
                payOnlineCommand.setEmail(email);
                payOnlineCommand.setCommand(command);
                payOnlineCommand.setCurrency(currency);
                payOnlineCommand.setAmount(amount);
                payOnlineCommand.setCardNumber(cardNumber);
                payOnlineCommand.setCommerciant(commerciant);
                payOnlineCommand.setTimestamp(timestamp);
                payOnlineCommand.setUsers(users);
                payOnlineCommand.setExchangeRates(exchangeRates);
                payOnlineCommand.setContext(context);
                payOnlineCommand.setOutput(output);
                return payOnlineCommand;

            case "sendMoney":
                SendMoneyCommand sendMoneyCommand = new SendMoneyCommand();
                sendMoneyCommand.setAccountFrom(account);
                sendMoneyCommand.setAccountTo(receiver);
                sendMoneyCommand.setAmount(amount);
                sendMoneyCommand.setDescription(description);
                sendMoneyCommand.setTimestamp(timestamp);
                sendMoneyCommand.setUsers(users);
                sendMoneyCommand.setExchangeRates(exchangeRates);
                sendMoneyCommand.setContext(context);
                sendMoneyCommand.setOutput(output);
                return sendMoneyCommand;

            case "printTransactions":
                PrintTransactionsCommand printTransactionsCommand = new PrintTransactionsCommand();
                printTransactionsCommand.setOutput(output);
                printTransactionsCommand.setEmail(email);
                printTransactionsCommand.setUsers(users);
                printTransactionsCommand.setTimestamp(timestamp);
                return printTransactionsCommand;

            case "setMinimumBalance":
                SetMinimumBalanceCommand setMinimumBalanceCommand = new SetMinimumBalanceCommand();
                setMinimumBalanceCommand.setAccount(account);
                setMinimumBalanceCommand.setAmount(amount);
                setMinimumBalanceCommand.setUsers(users);
                return setMinimumBalanceCommand;

            case "checkCardStatus":
                CheckCardStatusCommand checkCardStatusCommand = new CheckCardStatusCommand();
                checkCardStatusCommand.setCardNumber(cardNumber);
                checkCardStatusCommand.setCommand(command);
                checkCardStatusCommand.setTimestamp(timestamp);
                checkCardStatusCommand.setUsers(users);
                checkCardStatusCommand.setContext(context);
                checkCardStatusCommand.setOutput(output);
                return checkCardStatusCommand;

            case "setAlias":
                SetAliasCommand setAliasCommand = new SetAliasCommand();
                setAliasCommand.setEmail(email);
                setAliasCommand.setAccount(account);
                setAliasCommand.setAlias(alias);
                setAliasCommand.setUsers(users);
                return setAliasCommand;

            case "changeInterestRate":
                ChangeInterestRateCommand changeInterestRateCommand
                        = new ChangeInterestRateCommand();
                changeInterestRateCommand.setAccount(account);
                changeInterestRateCommand.setTimestamp(timestamp);
                changeInterestRateCommand.setCommand(command);
                changeInterestRateCommand.setOutput(output);
                changeInterestRateCommand.setInterestRate(interestRate);
                changeInterestRateCommand.setUsers(users);
                changeInterestRateCommand.setContext(context);
                return changeInterestRateCommand;

            case "addInterest":
                AddInterestCommand addInterestCommand = new AddInterestCommand();
                addInterestCommand.setAccount(account);
                addInterestCommand.setTimestamp(timestamp);
                addInterestCommand.setCommand(command);
                addInterestCommand.setOutput(output);
                addInterestCommand.setUsers(users);
                addInterestCommand.setContext(context);
                return addInterestCommand;

            case "splitPayment":
                SplitPaymentCommand splitPaymentCommand = new SplitPaymentCommand();
                splitPaymentCommand.setAccounts(accounts);
                splitPaymentCommand.setCurrency(currency);
                splitPaymentCommand.setAmount(amount);
                splitPaymentCommand.setTimestamp(timestamp);
                splitPaymentCommand.setUsers(users);
                splitPaymentCommand.setExchangeRates(exchangeRates);
                splitPaymentCommand.setContext(context);
                splitPaymentCommand.setOutput(output);
                return splitPaymentCommand;

            case "report":
                ReportCommand reportCommand = new ReportCommand();
                reportCommand.setOutput(output);
                reportCommand.setCommand(command);
                reportCommand.setStartTimestamp(startTimestamp);
                reportCommand.setEndTimestamp(endTimestamp);
                reportCommand.setTimestamp(timestamp);
                reportCommand.setAccount(account);
                reportCommand.setUsers(users);
                reportCommand.setContext(context);
                return reportCommand;

            case "spendingsReport":
                SpendingsReportCommand spendingsReportCommand = new SpendingsReportCommand();
                spendingsReportCommand.setOutput(output);
                spendingsReportCommand.setCommand(command);
                spendingsReportCommand.setStartTimestamp(startTimestamp);
                spendingsReportCommand.setEndTimestamp(endTimestamp);
                spendingsReportCommand.setTimestamp(timestamp);
                spendingsReportCommand.setAccount(account);
                spendingsReportCommand.setUsers(users);
                spendingsReportCommand.setContext(context);
                return spendingsReportCommand;

            default:
                return null;
        }

    }
}
