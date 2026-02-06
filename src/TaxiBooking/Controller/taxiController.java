package TaxiBooking.Controller;
import  TaxiBooking.Models.booking;

import  TaxiBooking.Models.taxi;
import java.util.ArrayList;

public class taxiController {
    int id=1;
    ArrayList<taxi> taxis=new ArrayList<>();
    public void book(char pickup,char drop,int pickUpTime){
        taxi selectedTaxi=null;
        int minDistance=Integer.MAX_VALUE;
        for(taxi taxi:taxis){
            if(taxi.isAvailable(pickUpTime)){
                int distance=Math.abs(taxi.currentPoint-pickup);
                if(minDistance > distance|| (minDistance==distance && selectedTaxi.totalEarning>taxi.totalEarning)){
                    selectedTaxi=taxi;
                    minDistance=distance;
                }

            }
        }
        if(selectedTaxi==null){
            System.out.println("No available Taxi to Book");
            return;
        }
        int dropTime=pickUpTime+Math.abs(drop-pickup);
        int amount=selectedTaxi.calculateEarning(pickup,drop);
        selectedTaxi.dropTime=dropTime;
        int bookingId=selectedTaxi.bookings.size()+1;
        booking book=selectedTaxi.addBooking(bookingId,pickup,drop,amount);
        System.out.println(book);
        selectedTaxi.currentPoint = drop;
        selectedTaxi.totalEarning += amount;

    }

    public void InitialiseTaxi(int n){
        for (int i = 0; i < n; i++) {
            taxi taxi = new taxi(id++,'A', 0, 0);
            taxis.add(taxi);
        }
    }
    public void displayBookings(int currTaxiId){
        taxi selectedTaxi=null;
        for (taxi taxi:taxis){
            if(taxi.id==currTaxiId){
                selectedTaxi=taxi;
                break;
            }
        }
        for(booking booking:selectedTaxi.bookings){
            System.out.println(booking);
        }
    }
}
