package com.yurii.pavlenko;

/**
 * Service responsible for displaying user profile data.
 */
public class UserReporter {
    public void printUserProfile(User user) {
        System.out.println("User Profile - Name: " + user.userName + ", Age: " + user.userAge);
    }
}