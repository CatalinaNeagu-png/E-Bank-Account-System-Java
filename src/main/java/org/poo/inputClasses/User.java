package org.poo.inputClasses;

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

    public User(UserInput userData) {
        this.firstName = userData.getFirstName();
        this.lastName = userData.getLastName();
        this.email = userData.getEmail();
    }
}
