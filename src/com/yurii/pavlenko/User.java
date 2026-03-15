package com.yurii.pavlenko;

/**
 * Data model for a User profile.
 */
public class User {
    public String userName;
    public int userAge;

    /**
     * Constructor 1: Anonymous registration (no parameters).
     */
    public User() {
        this.userName = "Unknown";
        this.userAge = 0;
    }

    /**
     * Constructor 2: Named registration (name only).
     */
    public User(String name) {
        this.userName = name;
        this.userAge = 0;
    }
}