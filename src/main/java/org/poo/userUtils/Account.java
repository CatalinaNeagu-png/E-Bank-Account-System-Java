package org.poo.userUtils;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;

@Getter
@Setter
public final class Account {
    private String email;
    private String currency;
    private String accountType;
    private String IBAN;
    private String alias;
    private double balance;
    private double minimumBalance;
    private int timestamp;
    private double interestRate;
    private HashMap<String, ArrayList<Card>> cards;
    private ArrayList<Transaction> transactions;

    public Account(final String email, final String currency,
                   final String accountType, final String IBAN,
                   final int timestamp, final double interestRate) {
        this.email = email;
        this.currency = currency;
        this.accountType = accountType;
        this.IBAN = IBAN;
        this.alias = "";
        this.balance = 0;
        this.minimumBalance = 0;
        this.timestamp = timestamp;
        this.interestRate = interestRate;
        this.transactions = new ArrayList<>();
    }

    public Account(final String email, final String currency,
                   final String accountType, final String IBAN,
                   final int timestamp) {
        this.email = email;
        this.currency = currency;
        this.accountType = accountType;
        this.IBAN = IBAN;
        this.balance = 0;
        this.minimumBalance = 0;
        this.timestamp = timestamp;
        this.transactions = new ArrayList<>();
    }

    public Account() {

    }
}
