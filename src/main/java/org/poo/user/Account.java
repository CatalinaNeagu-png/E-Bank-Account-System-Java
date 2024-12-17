package org.poo.user;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;

@Getter
@Setter
public class Account {
    private String email;
    private String currency;
    private String accountType;
    private String IBAN;
    private double balance;
    private double minimumBalance;
    private int timestamp;
    private double interestRate;
    private HashMap<String, ArrayList<Card>> cards;

    public Account(String email, String currency, String accountType, String IBAN, int timestamp, double interestRate) {
        this.email = email;
        this.currency = currency;
        this.accountType = accountType;
        this.IBAN = IBAN;
        this.balance = 0;
        this.minimumBalance = 0;
        this.timestamp = timestamp;
        this.interestRate = interestRate;
    }

    public Account(String email, String currency, String accountType, String IBAN, int timestamp) {
        this.email = email;
        this.currency = currency;
        this.accountType = accountType;
        this.IBAN = IBAN;
        this.balance = 0;
        this.minimumBalance = 0;
        this.timestamp = timestamp;
    }

    public Account() {}
}
