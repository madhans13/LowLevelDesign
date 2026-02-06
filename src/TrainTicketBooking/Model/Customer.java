package TrainTicketBooking.Model;

public class Customer {
    String name;
    public int customerId;
    public int age;
    String gender;
    char birthPreference;
    char allocatedBirth;

    public Customer(String name, int customerId, int age, String gender, char birthPreference, char allocatedBirth) {
        this.name = name;
        this.customerId = customerId;
        this.age = age;
        this.gender = gender;
        this.birthPreference = birthPreference;
        this.allocatedBirth = allocatedBirth;
    }
}
