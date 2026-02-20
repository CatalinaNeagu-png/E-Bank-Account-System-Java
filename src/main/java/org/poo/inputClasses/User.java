package org.poo.inputClasses;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.fileio.UserInput;

import org.poo.userUtils.Account;

import java.util.ArrayList;

@Data
public final class User {
    private String firstName;
    private String lastName;
    private String email;
    private ArrayList<Account> accounts;
    private ArrayNode transactionArray;
    private ArrayNode commerciantsArray;
    private ObjectMapper objectMapper = new ObjectMapper();

    public User(final UserInput userData) {
        this.firstName = userData.getFirstName();
        this.lastName = userData.getLastName();
        this.email = userData.getEmail();
        this.transactionArray = objectMapper.createArrayNode();
        this.commerciantsArray = objectMapper.createArrayNode();
    }

    /**
     * Add transaction to the user.
     * @param transaction the transaction to be added
     */
    public void addTransaction(final ObjectNode transaction) {
        transactionArray.add(transaction);
    }
}
