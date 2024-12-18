package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.ExchangeAmount;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;
import org.poo.user.Account;

import java.util.*;

@Data
public final class SplitPaymentCommand extends Command {
    private List<String> accounts;
    private String currency;
    private double amount;
    private int timestamp;
    private ArrayList<User> users;
    private ArrayList<Exchange> exchangeRates;
    private ValidatorContext context;
    private ArrayNode output;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void execute() {
        double individualAmount = amount / accounts.size();
        boolean error = false;
        String lastAccountNoFunds = null;
        LinkedHashMap<Account, User> userMap = orderAccounts(users, accounts);
        HashSet<User> processedUsers = new HashSet<>();

        ObjectNode baseTransaction = objectMapper.createObjectNode();
        baseTransaction.put("timestamp", timestamp);
        baseTransaction.put("currency", currency);
        String formattedAmount = String.format("%.2f", amount);
        baseTransaction.put("description", "Split payment of " + formattedAmount + " " + currency);
        baseTransaction.put("amount", individualAmount);

        ArrayNode involvedAccountsNode = objectMapper.createArrayNode();
        for (String acc : accounts) {
            involvedAccountsNode.add(acc);
        }
        baseTransaction.set("involvedAccounts", involvedAccountsNode);
        for (Account account : userMap.keySet()) {
            double finalAmount;
            double currentConvertedAmount = 0.0;

            if (!account.getCurrency().equals(currency)) {
                this.setExchangeRates(exchangeRates);
                this.setAmount(individualAmount);
                this.setCurrency(currency);
                context.setValidator(new ExchangeAmount());
                double[] convertedAmount = new double[1];
                context.validate(this, userMap.get(account), output, account, convertedAmount);
                currentConvertedAmount = convertedAmount[0];
            }

            finalAmount = currentConvertedAmount != 0 ? currentConvertedAmount : individualAmount;

            if (account.getBalance() < finalAmount) {
                lastAccountNoFunds = account.getIBAN();
                error = true;
            }
        }

            for (Account account : userMap.keySet()) {
                double finalAmount;
                double convertedAmount = 0.0;

                if (!account.getCurrency().equals(currency)) {
                    this.setExchangeRates(exchangeRates);
                    this.setAmount(individualAmount);
                    this.setCurrency(currency);
                    context.setValidator(new ExchangeAmount());
                    double[] convertAmount = new double[1];
                    context.validate(this, userMap.get(account), output, account, convertAmount);
                    convertedAmount = convertAmount[0];
                }

                finalAmount = convertedAmount != 0 ? convertedAmount : individualAmount;

                if (account.getBalance() >= finalAmount && !error) {
                    account.setBalance(account.getBalance() - finalAmount);
                }

                ObjectNode initialTransaction = baseTransaction.deepCopy();

                if (error && lastAccountNoFunds != null) {
                    ObjectNode transaction = objectMapper.createObjectNode();
                    transaction.put("timestamp", timestamp);
                    transaction.put("amount", individualAmount);
                    transaction.put("currency", currency);
                    transaction.put("description", "Split payment of "
                            + formattedAmount + " " + currency);
                    transaction.put("error", "Account " + lastAccountNoFunds
                            + " has insufficient funds for a split payment.");
                    transaction.set("involvedAccounts", involvedAccountsNode);
                    userMap.get(account).addTransaction(transaction);
                } else {
                    userMap.get(account).addTransaction(initialTransaction);
                }
            }
    }

    /**
     * @param usersOrder           list of users
     * @param accountsToOrder list of accounts to order
     * @return a LinkedHashMap with the accounts and the users
     */
    public LinkedHashMap<Account, User> orderAccounts(final ArrayList<User> usersOrder,
                                                      final List<String> accountsToOrder) {
        LinkedHashMap<Account, User> userMap = new LinkedHashMap<>();
        for (String acc : accountsToOrder) {
            for (User u : usersOrder) {
                if (u.getAccounts() == null) {
                    continue;
                }
                for (Account account : u.getAccounts()) {
                    if (account.getIBAN().equals(acc)) {
                        userMap.put(account, u);
                    }
                }
            }
        }
        return userMap;
    }
}
