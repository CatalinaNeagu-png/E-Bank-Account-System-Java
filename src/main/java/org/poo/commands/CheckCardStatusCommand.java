package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.CardNotFound;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;
import org.poo.userUtils.Card;

import java.util.ArrayList;

@Data
public final class CheckCardStatusCommand extends Command {
    private String cardNumber;
    private String command;
    private int timestamp;
    private ArrayList<User> users;
    private ValidatorContext context;
    private ArrayNode output;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void execute() {
        for (User user : users) {
            if (user.getAccounts() == null) {
                continue;
            }
                for (Account account : user.getAccounts()) {
                    if (account.getCards() == null) {
                        continue;
                    }
                        for (Card card : account.getCards().get(account.getIBAN())) {
                            if (card.getCardNumber().equals(this.cardNumber)) {
                                if (account.getBalance() <= account.getMinimumBalance()) {
                                    card.setStatus("frozen");
                                    ObjectNode transaction = objectMapper.createObjectNode();
                                    transaction.put("timestamp", timestamp);
                                    transaction.put("description", "You have reached the minimum "
                                            + "amount of funds, the card will be frozen");
                                    user.addTransaction(transaction);
                                }
                                return;
                            }
                        }
                        this.setTimestamp(timestamp);
                        this.setCommand(command);
                        context.setValidator(new CardNotFound());
                        context.validate(this, user, output, null, null);
                        return;
                }
        }
    }
}
