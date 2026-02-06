package TrainTicketBooking.Model;

import java.util.*;

public class Train {
    Map<String,Ticket> bookedTickets=new LinkedHashMap<>();
    HashMap<Character,Integer> availableBerths=new HashMap<Character, Integer>();
    Queue<Ticket> RAC=new LinkedList<>();
    Queue<Ticket> waitingList=new LinkedList<>();
    int racSize;
    int wlSize;
    int TicketId =1;
    public Train(int n,int racSize,int wL) {
        int birth=n/3;
        HashMap<Character,Integer> temp=new HashMap<>();
        temp.put('U',birth);
        temp.put('L',birth);
        temp.put('M',birth);
        this.racSize=racSize;
        this.wlSize=wL;
        this.availableBerths = temp;
    }

    public Map<String, Ticket> getBookedTickets() {
        return bookedTickets;
    }

    public void setBookedTickets(Map<String, Ticket> bookedTickets) {
        this.bookedTickets = bookedTickets;
    }

    public HashMap<Character, Integer> getAvailableBerths() {
        return availableBerths;
    }

    public void setAvailableBerths(HashMap<Character, Integer> availableBerths) {
        this.availableBerths = availableBerths;
    }

    public Queue<Ticket> getRAC() {
        return RAC;
    }

    public void setRAC(Queue<Ticket> RAC) {
        this.RAC = RAC;
    }

    public Queue<Ticket> getWaitingList() {
        return waitingList;
    }

    public void setWaitingList(Queue<Ticket> waitingList) {
        this.waitingList = waitingList;
    }

    public int getRacSize() {
        return racSize;
    }

    public void setRacSize(int racSize) {
        this.racSize = racSize;
    }

    public int getWlSize() {
        return wlSize;
    }

    public void setWlSize(int wlSize) {
        this.wlSize = wlSize;
    }

    public int getTicketId() {
        return TicketId;
    }

    public void setTicketId(int ticketId) {
        TicketId = ticketId;
    }
}
