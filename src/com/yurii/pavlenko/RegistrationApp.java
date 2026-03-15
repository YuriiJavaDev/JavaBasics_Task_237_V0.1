package com.yurii.pavlenko;

/**
 * Main application for the User Registration System.
 */
public class RegistrationApp {

    public static void main(String[] args) {
        UserRegistrationService service = new UserRegistrationService();
        UserReporter reporter = new UserReporter();

        // Registering two types of users
        User anonymousUser = service.createQuickProfile();
        User namedUser = service.createNamedProfile("Alsu");

        System.out.println("[REGISTRATION]: Processing users...");

        // Displaying profile information
        reporter.printUserProfile(anonymousUser);
        reporter.printUserProfile(namedUser);
    }
}