package org.poo.userUtils;

import lombok.Data;

@Data
public final class Card {
    private String cardNumber;
    private String status;
    private String account;
    private boolean isUsed;
    private boolean isOneTime;

    public Card(final String cardNumber, final String status,
                final String account) {
        this.cardNumber = cardNumber;
        this.status = status;
        this.account = account;
        this.isUsed = false;
        this.isOneTime = false;
    }

    public Card() {

    }
}
