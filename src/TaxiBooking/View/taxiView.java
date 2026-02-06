package TaxiBooking.View;
import TaxiBooking.Controller.taxiController;

import java.util.Scanner;

public class taxiView {
    Scanner sc=new Scanner(System.in);
    taxiController taxi=new taxiController();
    public void start(int n) {
        taxi.InitialiseTaxi(n);
        while (true) {
            System.out.println("Enter the choice");
            System.out.println("1.Book Taxi");
            System.out.println("2.Display Taxi Bookings");
            System.out.println("3.Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Pick Up(A-F)");
                    char pickup = sc.next().charAt(0);
                    System.out.println("Drop (A-F)");
                    char drop = sc.next().charAt(0);
                    System.out.println("Enter pickup Time");
                    int pickupTime= sc.nextInt();
                    taxi.book(pickup,drop,pickupTime);
                    break;
                case 2:
                    System.out.println("Taxi id(1-6)");
                    int taxiId = sc.nextInt();
                    taxi.displayBookings(taxiId);
                    break;
                case 3:
                    return;
            }

            }
        }

}
