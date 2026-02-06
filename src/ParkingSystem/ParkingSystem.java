package ParkingSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ParkingSystem {
    Scanner sc=new Scanner(System.in);
    ArrayList<Vehicle> vehicles=new ArrayList<>();
    ParkingBuilding building=new ParkingBuilding();
    public void start(){
        while(true){
            System.out.println("Enter the choice");
            System.out.println("1.Register Vehicle");
            System.out.println("2.Print Vehicle");
            System.out.println("3.Set Total Floors and Slots in each floor");
            System.out.println("4.Park Cars");
            int choice=sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("UserName");
                    String user=sc.next();
                    System.out.println("Vehicle Number");
                    String number=sc.next();
                    System.out.println("Wallet credit");
                    int balance=sc.nextInt();
                    Vehicle vehicle=new Vehicle(user,number,balance);
                    vehicles.add(vehicle);
                    break;
                case 2:
                    for (Vehicle vehicle1:vehicles){
                        System.out.println(vehicle1);
                    }
                    break;
                case 3:
                    int floor=sc.nextInt();
                    for (int i = 0; i < floor; i++) {
                        System.out.println("slots of each floor"+i);
                        int slots=sc.nextInt();
                        building.SetFloor(i,slots);
                    }
                    break;
                case 4:
                    System.out.println("Number of vehicles to be parked");
                    int n=sc.nextInt();
                    String[] parks=new String[n];
                    for (int i = 0; i < n; i++) {
                        System.out.println("Enter vehicles in specific format with delimeter |");
                        parks[i]=sc.next();
                    }
                    HashMap<Integer,Vehicle> transactions=new HashMap<>();
                    for (String park:parks) {
                        String[] temp=park.split("\\|");
                            if(temp[0].equals("EN")){
//                                if(VerifyUser(temp[1])) {
                                    if (building.park(temp[1], temp[3],temp[2])) {
                                        Vehicle curr=null;
                                        for (Vehicle vehicle1:vehicles){
                                            if(vehicle1.number.equals(temp[2])){
                                                curr=vehicle1;
                                            }
                                        }
                                        if(curr!=null){
                                            int time=Integer.parseInt(temp[2]);
                                            transactions.put(time,curr);
                                        }
                                        System.out.println("Slot Booked");
                                    } else {
                                        System.out.println("No Available Slots");
                                    }
                                }
//                                else{
//                                    System.out.println("Vehicle is Not Registered on Our Company");
//                                }

                            }

                        }
                    }
//                    break;
            }


        public boolean VerifyUser(String number){
           for (Vehicle vehicle:vehicles){
               if (vehicle.number.equals(number)){
                   return true;
               }
           }
           return false;
        }
    }

