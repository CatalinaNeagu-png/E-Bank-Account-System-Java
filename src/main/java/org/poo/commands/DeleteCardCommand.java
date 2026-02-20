package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;
import org.poo.userUtils.Card;

import java.util.ArrayList;

@Data
public final class DeleteCardCommand extends Command {
    private String email;
    private String cardNumber;
    private int timestamp;
    private ArrayList<User> users;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getAccounts() == null) {
                continue;
            }
            if (user.getEmail().equals(this.email)) {
                for (Account account : user.getAccounts()) {
                    if (account.getCards() == null) {
                        continue;
                    }
                    if (account.getCards().get(account.getIBAN()) == null) {
                        continue;
                    }
                    for (Card card : account.getCards().get(account.getIBAN())) {
                        if (card.getCardNumber().equals(this.cardNumber)) {
                            account.getCards().get(account.getIBAN()).remove(card);
                            ObjectNode transaction = objectMapper.createObjectNode();
                            transaction.put("timestamp", timestamp);
                            transaction.put("description", "The card has been destroyed");
                            transaction.put("cardHolder", email);
                            transaction.put("card", card.getCardNumber());
                            transaction.put("account", account.getIBAN());
                            user.addTransaction(transaction);
                            break;
                        }
                    }
                }
            }
        }
    }
}
