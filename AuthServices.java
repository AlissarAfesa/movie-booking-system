package useradministration;

import java.util.ArrayList;

public class AuthServices {

    public void Register(String firstName, String lastName, String email, String password, ArrayList<User> users) {
        String noSpacesEmail = email.trim();

        for (User checkUser : users) {
            if (checkUser.getemail().trim().equalsIgnoreCase(noSpacesEmail)) {
                System.out.println("\nEmail already exists :/");
                return;
            }
        }

        if (!noSpacesEmail.contains("@")) {
            System.out.println("Invalid Email :/");
        } else {
            Customer newCustomer = new Customer(firstName.trim(), lastName.trim(), email, password.trim());
            users.add(newCustomer);
            System.out.println("\nRegistration Successful! :) ");
        }
    }

    public User Login(String email, String password, ArrayList<User> users) {
        String emailAuth = email.trim();

        for (User logUser : users) {
            if (logUser.getemail().trim().equalsIgnoreCase(emailAuth)
                    && logUser.getpassword().equals(password)) {

                System.out.println("\nWelcome Back:" + logUser.getfullName());
                String username = emailAuth.split("@")[0];
                System.out.println("Username = " + username);

                logUser.displayMenu();
                return logUser;
            }
        }
        System.out.println("Invalid Credentials :/");
        return null;
    }
}
