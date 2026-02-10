package parkingLotSystem;

import java.util.Scanner;

public class UserView {
    public static void main(String[] args) {
        ParkingSystem ps=new ParkingSystem(2,3);
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("Enter choice");
            System.out.println("1.To book");
            int choice =sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("enter vehicle number :");
                    String Vnumber=sc.next();
                    System.out.println("Enter Time :");
                    int name=sc.nextInt();
                    ps.book(Vnumber,name);
                    break;
            }
        }
    }
}
