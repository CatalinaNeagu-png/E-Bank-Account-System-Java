package org.poo.exceptions;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.Exchange;
import org.poo.inputClasses.User;
import org.poo.user.Account;

import java.util.*;

public class ExchangeAmount implements InputValidator {
    private Map<String, List<Pair<String, Double>>> graph;

    @Override
    public void validate(Command command, User user, ArrayNode output, Account account, double[] convertedAmount) {
        graph = new HashMap<>();


        if(command.getExchangeRates() == null) {
            return;
        }

        List<Exchange> exchangeRates = command.getExchangeRates();
        buildGraph(exchangeRates);

        String fromCurrency = command.getCurrency();
        String toCurrency = account.getCurrency();
        double amount = command.getAmount();

        double exchangeRate = getExchangeRate(fromCurrency, toCurrency);
        if (exchangeRate == -1) {
        } else {
            convertedAmount[0] = amount * exchangeRate;
        }
    }

    private void buildGraph(List<Exchange> exchangeRates) {
        for (Exchange exchange : exchangeRates) {
            graph.computeIfAbsent(exchange.getFrom(), k -> new ArrayList<>())
                    .add(new Pair<>(exchange.getTo(), exchange.getRate()));
            graph.computeIfAbsent(exchange.getTo(), k -> new ArrayList<>())
                    .add(new Pair<>(exchange.getFrom(), 1.0 / exchange.getRate()));
        }
    }

    public double getExchangeRate(String from, String to) {
        if(from == null || to == null) {
            return -1;
        }

        if (from.equals(to)) return 1.0;
        Set<String> visited = new HashSet<>();
        return dfs(from, to, 1.0, visited);
    }

    private double dfs(String current, String target, double rate, Set<String> visited) {
        if (current.equals(target)) return rate;
        visited.add(current);

        if (!graph.containsKey(current)) return -1;

        for (Pair<String, Double> neighbor : graph.get(current)) {
            String nextCurrency = neighbor.getKey();
            double nextRate = neighbor.getValue();

            if (!visited.contains(nextCurrency)) {
                double result = dfs(nextCurrency, target, rate * nextRate, visited);
                if (result != -1) return result;
            }
        }
        return -1;
    }
}
