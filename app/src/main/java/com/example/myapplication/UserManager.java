package com.example.myapplication;

import java.util.HashMap;
import java.util.Map;

/**
 * A simple in-memory user store for the application lifecycle.
 * This acts as a fake database.
 */
public class UserManager {

    private static UserManager instance;
    private final Map<String, String> users = new HashMap<>();

    private UserManager() {
        // The hard-coded admin user is added by default.
        users.put("admin", "password");
    }

    public static synchronized UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    /**
     * Validates user credentials.
     * @param username The username to check.
     * @param password The password to check.
     * @return true if the credentials are valid, false otherwise.
     */
    public boolean validateUser(String username, String password) {
        String storedPassword = users.get(username);
        return storedPassword != null && storedPassword.equals(password);
    }

    /**
     * Adds a new user to the in-memory store.
     * @param username The username of the new user.
     * @param password The password of the new user.
     * @return true if the user was added successfully, false if the user already exists.
     */
    public boolean addUser(String username, String password) {
        if (users.containsKey(username)) {
            return false; // User already exists
        }
        users.put(username, password);
        return true;
    }
}
