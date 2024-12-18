package org.poo.inputClasses;

import lombok.Data;
import org.poo.fileio.ExchangeInput;

@Data
public class Exchange {
    private String from;
    private String to;
    private double rate;
    private int timestamp;

    public Exchange(final ExchangeInput exchangeData) {
        this.from = exchangeData.getFrom();
        this.to = exchangeData.getTo();
        this.rate = exchangeData.getRate();
        this.timestamp = exchangeData.getTimestamp();
    }
}
