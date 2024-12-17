package org.poo.inputClasses;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import org.poo.fileio.UserInput;

import org.poo.user.Account;

import java.util.ArrayList;
import java.util.HashMap;

@Data
public class User {
    private String firstName;
    private String lastName;
    private String email;
    private ArrayList<Account> accounts;
    private ArrayNode outputArray;
    ObjectMapper objectMapper = new ObjectMapper();

    public User(UserInput userData) {
        this.firstName = userData.getFirstName();
        this.lastName = userData.getLastName();
        this.email = userData.getEmail();
        this.outputArray = objectMapper.createArrayNode();
    }

    public void addTransaction(ObjectNode transaction) {
        outputArray.add(transaction); // Append the transaction to the shared array
    }
}
