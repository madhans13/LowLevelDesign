package ParkingSystem;

public class Vehicle {
    String number;
    String owner;
    int balance;

    public Vehicle(String number, String owner, int balance) {
        this.number = number;
        this.owner = owner;
        this.balance = balance;
    }


    @Override
    public String toString() {
        return "Vehicle{" +
                "number='" + number + '\'' +
                ", owner='" + owner + '\'' +
                ", balance=" + balance +
                '}';
    }
}
