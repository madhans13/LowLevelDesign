package TrainTicketBooking.View;

import TrainTicketBooking.Controller.BookingController;
import TrainTicketBooking.Model.Train;

import java.util.Scanner;

public class booking {
    public static void main(String[] args) {
         Train train=new Train(3,1,1);
        Scanner sc=new Scanner(System.in);
        BookingController bookingController=new BookingController(train);
         while (true){
             System.out.println("enter number to select");
             System.out.println("1.book");
             System.out.println("2.listBookings");
             System.out.println("3.Available Tickets");
             System.out.println("4.Cancel Ticket");
             int choice=sc.nextInt();
             switch (choice){
                 case 1:
                     System.out.println("Enter passenger name:");
                     String name=sc.next();
                     System.out.println("Age:");
                     int age=sc.nextInt();
                     System.out.println("Gender");
                     String gender=sc.next();
                     System.out.println("Birth Preference:");
                     char preference=sc.next().charAt(0);
                     bookingController.book(preference,name,age,gender);
                     break;
                 case 2:
                     bookingController.listBookings();
                     break;
                 case 3:
                     bookingController.availableTickets();
                     break;
                 case 4:
                     String ticketId=sc.next();
                     bookingController.cancel(ticketId);
                     break;
                 case 5:

             }

         }

    }
}
