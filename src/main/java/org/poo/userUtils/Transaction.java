package org.poo.userUtils;

import lombok.Data;

@Data
public final class Transaction {
    private String email;
    private String commerciant;
    private String account;
    private String type;
    private double amount;
    private int timestamp;

    public Transaction(final String email, final String account,
                       final String commerciant, final String type,
                       final double amount, final int timestamp) {
        this.email = email;
        this.commerciant = commerciant;
        this.account = account;
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
    }
}
