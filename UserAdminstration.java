package useradministration;

import java.util.ArrayList;
import java.util.Scanner;

public class UserAdminstration {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();
        AuthServices authorize = new AuthServices();

        ArrayList<Movie> movieCatalog = new ArrayList<>();
        movieCatalog.add(new Movie("The Conjuring", "05:00 PM"));
        movieCatalog.add(new Movie("Anabelle", "08:30 PM"));
        movieCatalog.add(new Movie("The Nun", "11:00 PM"));

        while (true) {
            System.out.println("\nEnter Choice 1, 2 or 3:");
            System.out.println("1. Register");
            System.out.println("2. Login & Book movie");
            System.out.println("3. Exit");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter First Name: ");
                String firstName = scanner.nextLine();

                System.out.print("Enter Last Name: ");
                String lastName = scanner.nextLine();

                System.out.print("Enter Email: ");
                String email = scanner.nextLine();

                System.out.print("Enter Password: ");
                String password = scanner.nextLine();

                authorize.Register(firstName, lastName, email, password, users);

            } else if (choice.equals("2")) {
                System.out.print("Enter Email to login: ");
                String email = scanner.nextLine();
                System.out.print("Enter Password to login: ");
                String password = scanner.nextLine();

                User loggedUser = authorize.Login(email, password, users);

                if (loggedUser != null) {
                    loggedUser.Menu(scanner, movieCatalog);
                }
            } else if (choice.equals("3")) {
                System.out.println("Thank You! :]");
                break;
            }
        }
    }
}
