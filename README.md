# Online Service: User Profile Initialization (JavaBasics_Task_237_V0.1)

## 📖 Description
In modern web services, user onboarding must be seamless. This project models a `User` entity with flexible registration paths. By using **Constructor Overloading**, we handle two common scenarios: anonymous "quick" registration and basic "named" registration. The system ensures that even without user input, every profile is initialized with safe default values ("Unknown" and age 0), maintaining data consistency across the platform.

## 📋 Requirements Compliance
- **Overloaded Constructors**: Implemented a no-args constructor and a single-parameter (name) constructor.
- **Default Value Logic**: Automatically assigns "Unknown" and 0 for missing data points.
- **State Integrity**: Utilized the `this` keyword to ensure correct mapping of input to object fields.
- **Architectural Separation**: Cleanly divided the project into Model, Service, and Reporter layers.
- **Naming Conventions**: Followed PascalCase for classes and camelCase for methods.

## 🚀 Architectural Stack
- Java 8+ (Constructors, Default States, SRP)

## 🏗️ Implementation Details
- **User**: The Model. Defines the profile structure and default values.
- **UserRegistrationService**: The Logic. Acts as the entry point for new sign-ups.
- **UserReporter**: The View. Formats and displays profile data.
- **RegistrationApp**: The Orchestrator. Executes the registration simulation.

## 📋 Expected result
```text
[REGISTRATION]: Processing users...
User Profile - Name: Unknown, Age: 0
User Profile - Name: Alsu, Age: 0
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_237/
                ├── src/
                │   └── com/
                │       └── yurii/
                │           └── pavlenko/
                │               ├── User.java
                │               ├── UserRegistrationService.java
                │               ├── UserReporter.java
                │               └── RegistrationApp.java
                └── README.md

Code
```java
package com.yurii.pavlenko;

public class RegistrationApp {

    public static void main(String[] args) {
        UserRegistrationService service = new UserRegistrationService();
        UserReporter reporter = new UserReporter();

        User anonymousUser = service.createQuickProfile();
        User namedUser = service.createNamedProfile("Alsu");

        System.out.println("[REGISTRATION]: Processing users...");

        reporter.printUserProfile(anonymousUser);
        reporter.printUserProfile(namedUser);
    }
}
```
```java
package com.yurii.pavlenko;

public class User {
    public String userName;
    public int userAge;

    public User() {
        this.userName = "Unknown";
        this.userAge = 0;
    }

    public User(String name) {
        this.userName = name;
        this.userAge = 0;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
