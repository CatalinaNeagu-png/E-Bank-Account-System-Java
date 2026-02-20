package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.commandUtils.Command;
import org.poo.exceptions.ValidatorContext;
import org.poo.inputClasses.User;
import org.poo.userUtils.Account;
import org.poo.userUtils.Card;

import java.util.ArrayList;

@Data
public final class PrintUsersCommand extends Command {
    private ArrayList<User> users;
    private int timestamp;
    private ArrayNode output;
    private ValidatorContext context;

    @Override
    public void execute() {
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode result = objectMapper.createObjectNode();

        result.put("command", "printUsers");

        ArrayNode usersArray = result.putArray("output");

        for (User user : users) {
            ObjectNode userNode = objectMapper.createObjectNode();
            userNode.put("firstName", user.getFirstName());
            userNode.put("lastName", user.getLastName());
            userNode.put("email", user.getEmail());

            ArrayNode accountsArray = userNode.putArray("accounts");
            if (user.getAccounts() != null) {
                for (Account account : user.getAccounts()) {
                    ObjectNode accountNode = objectMapper.createObjectNode();
                    accountNode.put("balance", account.getBalance());

                    ArrayNode cardsArray = accountNode.putArray("cards");
                    if (account.getCards() != null) {
                        for (Card card : account.getCards().get(account.getIBAN())) {
                            ObjectNode cardNode = objectMapper.createObjectNode();
                            cardNode.put("cardNumber", card.getCardNumber());
                            cardNode.put("status", card.getStatus());
                            cardsArray.add(cardNode);
                        }
                    }
                    accountNode.put("currency", account.getCurrency());
                    accountNode.put("IBAN", account.getIBAN());
                    accountNode.put("type", account.getAccountType());

                    accountsArray.add(accountNode);
                }
            }
            usersArray.add(userNode);
        }

        result.put("timestamp", timestamp);
        output.add(result);
    }
}
