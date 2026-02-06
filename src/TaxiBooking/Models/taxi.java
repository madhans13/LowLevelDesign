package TaxiBooking.Models;

import java.util.ArrayList;

public class taxi {
    public ArrayList<booking> bookings=new ArrayList<>();
    public int id;
    public char currentPoint;
    public int dropTime;
    public int totalEarning;
    public booking addBooking(int id,char pickup,char drop,int fare){

        booking book=new booking(id,pickup,drop,fare);
        bookings.add(book);
        return book;
    }

    public taxi( int id,char currentPoint, int dropTime, int totalEarning) {
        this.id=id;
        this.currentPoint = currentPoint;
        this.dropTime = dropTime;
        this.totalEarning = totalEarning;
    }

    public boolean isAvailable(int pickup) {
        return pickup >= dropTime;
    }

    public int calculateEarning(char pickup, char drop) {
        return Math.max(100,(Math.abs(pickup-drop)-5)*10);
    }
}
