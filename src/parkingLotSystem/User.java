package parkingLotSystem;

import java.util.ArrayList;

public class User {
    String name;
    String vehicleNum;
    int balance;
    ArrayList<UserTransaction> transactions=new ArrayList<>();
    public User(String name,String vehicle,int balance){
        this.balance=balance;
        this.name=name;
        this.vehicleNum=vehicle;
    }

}
