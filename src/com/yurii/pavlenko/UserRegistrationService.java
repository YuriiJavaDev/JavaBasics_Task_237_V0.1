package com.yurii.pavlenko;

/**
 * Service class handling user signup logic.
 */
public class UserRegistrationService {

    public User createQuickProfile() {
        return new User();
    }

    public User createNamedProfile(String name) {
        return new User(name);
    }
}