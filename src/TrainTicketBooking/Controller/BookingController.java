package TrainTicketBooking.Controller;

import TrainTicketBooking.Model.Ticket;
import TrainTicketBooking.Model.Train;

public class BookingController {
    private Train train;

    public BookingController(Train train) {
        this.train = train;
    }
    int TicketId=1;
    public void book(char preferedBirth,String name,int age,String gender){
        if(train.getAvailableBerths().get(preferedBirth)>0){
            train.getAvailableBerths().put(preferedBirth,train.getAvailableBerths().get(preferedBirth)-1);
            Ticket ticket=new Ticket("T"+ TicketId++,name,preferedBirth,age,gender);
            train.getBookedTickets().put(ticket.ticketId,ticket);
            System.out.println("Successfully Booked the ticket on preferred birth");
        }
        else if(((age>=60 || gender.equals("female")) && train.getAvailableBerths().get('L')>0) || train.getAvailableBerths().get('L')>0){
            train.getAvailableBerths().put('L',train.getAvailableBerths().get('L')-1);
            Ticket ticket=new Ticket("T"+ TicketId++,name,'L',age,gender);
            train.getBookedTickets().put(ticket.ticketId,ticket);
            System.out.println("Successfully Booked the ticket on lower birth");
        }
        else if(train.getAvailableBerths().get('M')>0){
            train.getAvailableBerths().put('M',train.getAvailableBerths().get('M')-1);
            Ticket ticket=new Ticket("T"+ TicketId++,name,'M',age,gender);
            train.getBookedTickets().put(ticket.ticketId,ticket);
            System.out.println("Successfully Booked the ticket on Middle birth");
        }
        else if(train.getAvailableBerths().get('U')>0){
            train.getAvailableBerths().put('U',train.getAvailableBerths().get('U')-1);
            Ticket ticket=new Ticket("T"+ TicketId++,name,'U',age,gender);
            train.getBookedTickets().put(ticket.ticketId,ticket);
            System.out.println("Successfully Booked the ticket on Upper birth");
        }
        else{
            if(train.getRAC().size()<train.getRacSize()){
                Ticket ticket=new Ticket("T"+ TicketId++,name,'U',age,gender);
                train.getBookedTickets().put(ticket.ticketId,ticket);
                System.out.println("Successfully Booked the ticket on RAC");
                train.getRAC().offer(ticket);
            } else if (train.getWaitingList().size()<train.getWlSize()) {
                Ticket ticket=new Ticket("T"+ TicketId++,name,'U',age,gender);
                train.getBookedTickets().put(ticket.ticketId,ticket);
                System.out.println("Successfully Booked the ticket on WaitingList");
                train.getWaitingList().offer(ticket);
            }
            else{
                System.out.println("No Available Tickets to Book");
            }
        }
    }
    public void listBookings(){
        for (Ticket ticket:train.getBookedTickets().values()) {
            System.out.println(ticket);
        }
    }


    public void availableTickets(){
        System.out.println("Available Tickets in Lower Birth: " +train.getBookedTickets().get('L'));
        System.out.println("Available Tickets in Middle Birth: " +train.getBookedTickets().get('M'));
        System.out.println("Available Tickets in Upper Birth: " +train.getBookedTickets().get('U'));
        System.out.println("Available Tickets in RAC"+ Math.abs(train.getRAC().size()-train.getRacSize()));
        System.out.println("Available Tickets in WL"+ Math.abs(train.getWaitingList().size()-train.getWlSize()) );
    }
    public void cancel(String ticketId){
        Ticket ticket=train.getBookedTickets().get(ticketId);
        if(ticket!=null){
            char birt=ticket.birth;
            train.getAvailableBerths().put(birt,train.getAvailableBerths().get(birt)+1);
            if(!train.getRAC().isEmpty()){
                Ticket passenger=train.getRAC().poll();
                book(passenger.birth,passenger.passenger,passenger.age,passenger.gender);
                if(!train.getWaitingList().isEmpty()) {
                    train.getRAC().offer(train.getWaitingList().poll());
                }
            }
            train.getBookedTickets().remove(ticketId);
            System.out.println("Successfully cancelled ticket");
        }
        else{
            System.out.println("Ticket id does not exist");
        }
    }
}
