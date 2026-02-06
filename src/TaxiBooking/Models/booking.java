package TaxiBooking.Models;

public class booking {
    int id;
    char Pickup;
    char Drop;
    int Earning;
    public booking(int id,char Pickup,char Drop,int Earning){
        this.id=id;
        this.Drop=Drop;
        this.Earning=Earning;
        this.Pickup=Pickup;
    }

    @Override
    public String toString() {
        return "booking{" +
                "id=" + id +
                ", Pickup=" + Pickup +
                ", Drop=" + Drop +
                ", Earning=" + Earning +
                '}';
    }
}
