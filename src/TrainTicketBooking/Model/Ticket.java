package TrainTicketBooking.Model;

public class Ticket {
    public String ticketId;
    public String passenger;
    public char birth;
    public String gender;
    public int age;
    public Ticket(String ticketId, String passenger, char birth,int age,String gender) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.birth = birth;
        this.gender=gender;
        this.age=age;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId='" + ticketId + '\'' +
                ", passenger='" + passenger + '\'' +
                ", birth=" + birth +
                '}';
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getPassenger() {
        return passenger;
    }

    public void setPassenger(String passenger) {
        this.passenger = passenger;
    }

    public char getBirth() {
        return birth;
    }

    public void setBirth(char birth) {
        this.birth = birth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
