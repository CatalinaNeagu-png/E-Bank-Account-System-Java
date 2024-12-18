package org.poo.commandUtils;

import lombok.Data;
import org.poo.inputClasses.Exchange;

import java.util.ArrayList;
import java.util.List;

@Data
public abstract class Command {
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
    private ArrayList<Exchange> exchangeRates;
    private double convertedAmount;

    public Command() {

    }

    /**
     * Execute the command
     */
    public abstract void execute();
}
