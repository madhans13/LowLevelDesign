package parkingLotSystem;

import java.util.LinkedList;
import java.util.Queue;

public class Floor {
    int floorNo;
    int slots;
    Queue<ParkedVehicle> parkedVehicles=new LinkedList<>();
    int available;
    public Floor(int slots,int floorNo){
        this.slots=slots;
        this.available=slots;
        this.floorNo=floorNo;
    }
}
