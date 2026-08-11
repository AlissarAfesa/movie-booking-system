# Simple User Management & Movie Booking System

This project is a console-based Java application designed and implemented as part of the Object-Oriented Programming (OOP) learning journey.

The application went through the initial "Simple User Management System" requirement (Phase 1) and then upgraded into a **Movie Booking System** for the Phase 2 expansion.

---

### 1. Simple User Management (Phase 1)
- **Account Registration:** Users can sign up by providing their first name, last name, email, and password. The data is handled via the `register` method inside `AuthServices`.
- **Input Cleaning:** Applied `.trim()` to all incoming text strings to strip out any accidental leading or trailing white spaces before saving.
- **Email Validation:** The system runs a strict formatting check ensuring the email contains the `@` symbol. If it fails, it prints `Invalid email` and safely blocks registration.
- **Duplicate Prevention:** Before creating a user, the application loops through the dynamic database using `.equalsIgnoreCase()` to prevent registering duplicate email addresses.

### 2. System Expansion: Movie Booking (Phase 2)
- **OOP Inheritance:** Created a dedicated `Customer` class that extends the abstract `User` class to represent real-world users interactively browsing the platform.
- **State Management:** Tracks individual ticket properties including custom `movieName`, `seatNumber`, and a rolling `bookingStatus` ("Pending...", "Confirmed", or "Cancelled").
- **Dynamic Array Loading:** Manages users dynamically using an `ArrayList<User>` framework, supporting multiple accounts seamlessly while the program runs.


---

##  OOP Concepts Demonstrated with Code Examples

### 1. Abstraction
The core architecture uses an abstract base class (`public abstract class User`) to act as a structural blueprint for all user categories in the system.

### 2. Inheritance
The system implements code reusability via the `extends` keyword. The `Customer` subclass inherits profile variables directly from the parent class wrapper:
```java
public class Customer extends User {
    public Customer(String firstName, String lastName, String email, String password) {
        super(firstName, lastName, email, password); // Passes values to the parent constructor
    }
}
```

### 3. Polymorphism
The software handles role-specific routing through method overriding (`@Override`). A generic `User` reference invokes unique subclass logic dynamically at runtime:
```java
User loggedUser = authorize.login(email, password, users);
if (loggedUser != null) {
    loggedUser.menu(scanner, movieCatalog); // Executes Customer-specific menu logic dynamically
}
```

### 4. Encapsulation
Data integrity is maintained by setting all entity properties to `private` fields, forcing data read/write workflows through strict public standard methods:
```java
private String movieName;

public String getMovieName() { 
    return movieName; 
}
```

---

##  Class Structure
- `UserAdminstration.java`: Contains the main execution cycle and coordinates the terminal loop dashboard.
- `User.java`: The abstract baseline blueprint holding default profile values.
- `Customer.java`: Subclass extending user features to allow interactive ticket buying and choices.
- `AuthServices.java`: Handles the processing logic for validations, duplicates, and access control.
- `Movie.java`: Simple object representing film titles and showtimes.
