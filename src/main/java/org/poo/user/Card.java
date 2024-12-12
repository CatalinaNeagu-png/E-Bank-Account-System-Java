package org.poo.user;

import lombok.Data;

@Data
public class Card {
    private String cardNumber;
    private String status;
    private String account;
    private boolean isUsed;
    private boolean isOneTime;

    public Card(String cardNumber, String status, String account) {
        this.cardNumber = cardNumber;
        this.status = status;
        this.account = account;
        this.isUsed = false;
        this.isOneTime = false;
    }

    public Card() {}
}
