## E-Bank Account System

## 1. Introduction
This project is a simulation of an e-bank account system.
The system is designed to allow users to create accounts and cards, deposit and withdraw money, make transactions to commerciants and other accounts.
The system is designed to keep track of the user's balance and transaction history and to generate reports based on them.
The system is designed to be user-friendly and easy to use.

## 2. Technologies
The project is created with Java and uses Object-Oriented Programming principles.
The project is created with IntelliJ IDEA and uses JSON format for output.

## 3. Organization
The project is organized in the following way:
- The main class is `Main.java` which contains the main method.
- The project is divided into 8 packages: `bank`, `commands`, `commandUtils`, `exceptions`, `fileio`, `inputClasses`, `userUtils`, `utils`.

### 3.1. Packages
- The `bank` package contains the class `Bank`.
- The `commands` package contains the classes `AddAccountCommand`, `AddFundsCommand`, `AddInterestCommand`,
`ChangeInterestRateCommand`, `CheckCardStatusCommand`, `CreateCardCommand`, `CreateOneTimeCardCommand`,
`DeleteAccountCommand`, `DeleteCardCommand`, `PayOnlineCommand`, `PrintTransactionsCommand`, `PrintUsersCommand`,
`ReportCommand`, `SendMoneyCommnad`, `SetAliasCommand`, `SetMinimumBalanceCommand`, `SpendingsReportCommand`,
`SplitPaymentCommand`.
- The `commandUtils` package contains the class `Command`, `CommandBuilder`, `CommandFactory`, `CommandInvoker`.
- The `exceptions` package contains the classes `AccountDeleted`, `AccountNotDeleted`, `AccountNotFound`, `CardNotFound`,
`ExchangeAmount`, `NotSavingsAccount`, `NotSavingsAccountSpendingsReport`, `Pair`, `ValidatorContext` and the interface `InputValidator`.
- The `fileio` package contains the input classes `CommandInput`, `CommerciantInput`, `ExchangeInput`, `ObjectInput`, `UserInput`.
- The `inputClasses` package contains the classes `User`, `Exchange`.
- The `userUtils` package contains the classes `Account`, `Card`, `Transaction`.
- The `utils` package contains the classes `Utils`.

## 4. Implementation
The project is implemented using Object-Oriented Programming principles.
The project is implemented using the following design patterns:

### 4.1. Design Patterns ###
- **Command Pattern** : Since we have a lot of commands, we used the Command Pattern to encapsulate each command in a separate class.
- **Factory Pattern** : We received a list of commands from the input, and we used the Command Factory to create the corresponding command using only the necessary
  parameters for the type of command we want to create.
- **Builder Pattern** : For a better organization, we used the Command Builder to build the command and the Command Invoker to execute the command.
- **Strategy Pattern** : Since several errors, each with its own message, can occur during the execution of a command, we used the Strategy Pattern to create a ValidatorContext
  which is used to validate the input and throw the appropriate exception.

## 5. Usage
The user can create accounts and cards, deposit and withdraw money, make transactions to commerciants and other accounts.
The bank can check the balance and transaction history of a user or an account and generate reports based on them.

### 5.1. User Actions
The user has the following actions available:
- **Add account** : The user can add an account to the bank in its name, the user can have several accounts.
- **Add funds** : The user can add funds to an account.
- **Check card** status : The user can check the status of a card. The card may be active or frozen.
- **Create card** : The user can create a card for an account. An account can have several cards.
- **Create one-time card** : The user can create a one-time card for an account. The card can be used only once
and once used, a new one time card will be generated.
- **Delete account** : The user can delete an account from the bank.
- **Delete card** : The user can delete a card from an account.
- **Pay online** : The user can make a payment to a commerciant only by card.
- **Send money** : The user can send money from an account to another user.
- **Set alias** : The user can set an alias for an account.
- **Set minimum balance** : The user can set a minimum balance for an account. If the balance of the account is below the minimum balance, the card used will be frozen.
- **Split payment** : A payment can be split between several users.

### 5.2. Bank Actions
The bank has the following actions available:
- **Add interest** : The bank can add interest to an account.
- **Change interest rate** : The bank can change the interest rate.
- **Print transactions** : The bank can print the transactions of an account.
- **Print users** : The bank can print the users of the bank.
- **Report** : The bank can generate a report of the transactions of a user.
- **Spendings report** : The bank can generate a report of the spendings of an account.
- **Exchange amount** : The bank can exchange an amount from one currency to another if needed.

Since the exchange rates are not always directly given, the ExhangeaAmount class uses a dfs mechanism to find the exchange rate between two currencies.

Each action has a timestamp used to keep track of the time when the action was executed and
for the transactions that will be shown in reports with certain time intervals given.

## 6. Conclusion
The project is a simulation of an e-bank account system.
The project is designed to be user-friendly and easy to use.
The project is implemented using Object-Oriented Programming principles and design patterns.
The project is organized in a clear and structured way.
The project is designed to keep track of the user's balance and transaction history and to generate reports based on them.
