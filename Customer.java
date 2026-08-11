package useradministration;

import java.util.ArrayList;
import java.util.Scanner;

public class Customer extends User {
  
    private String movieName;
    private String seatNumber;
    private String bookingStatus;
    
    public Customer(String firstName, String lastName, String email, String password) {
        super(firstName, lastName, email, password);
        this.movieName = "None";
        this.seatNumber = "None";
        this.bookingStatus = "None";
    }

    @Override
    public void displayMenu() {
        System.out.println("Current Booked Movie: " + this.getMovieName());
        System.out.println("Booking Status: [" + this.getBookingStatus() + "]");
    }

    @Override
    public void Menu(Scanner scanner, ArrayList<Movie> movieCatalog) {
        System.out.println("\nAVAILABLE MOVIES:");
        for (int i = 0; i < movieCatalog.size(); i++) {
            Movie m = movieCatalog.get(i);
            System.out.println((i + 1) + ". " + m.getTitle() + " [" + m.getTime() + "]");
        }

        System.out.print("Select movie number: ");
        int movieChoice = scanner.nextInt() - 1; 
        scanner.nextLine();

        if (movieChoice >= 0 && movieChoice < movieCatalog.size()) {
            Movie selectedMovie = movieCatalog.get(movieChoice);

            System.out.print("Enter Seat Number (e.g., A12): ");
            String seat = scanner.nextLine();

            this.bookTicket(selectedMovie.getTitle(), seat);
            System.out.print("\nEnter choice (1 or 2): ");
            System.out.println("\n1. Confirm Booking");
            System.out.println("2. Cancel Booking");
            String statusInput = scanner.nextLine().trim();

            if (statusInput.equals("1")) {
                this.setBookingStatus(1); 
            } else if (statusInput.equals("2")) {
                this.setBookingStatus(2); 
            } else {
                System.out.println("Invalid choice. Status left as Pending...");
            }
        } else {
            System.out.println("Invalid movie choice.");
        }
    }

    public void bookTicket(String movie, String seat){
        this.movieName = movie;
        this.seatNumber = seat;
        this.bookingStatus = "Pending...";
        System.out.println("Booking successful");
    }

    public void setBookingStatus(int choice) {
        if (choice == 1) {
            this.bookingStatus = "Confirm";
            System.out.println("Confirmed! Enjoy your movie!");
        } else if (choice == 2) {
            this.bookingStatus = "Cancel";
            System.out.println(" Cancelled ");
        } else {
            System.out.println("Error: Invalid choice. Status unchanged.");
        }
    }

    public String getMovieName() {
        return movieName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }
}
