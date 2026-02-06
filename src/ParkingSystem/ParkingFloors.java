package ParkingSystem;

import java.util.Arrays;
import java.util.PriorityQueue;

public class ParkingFloors {
    int floorNo;
    int slots;
    int[] availableSlots;
    PriorityQueue<Integer> queue=new PriorityQueue<>();
    PriorityQueue<Integer> time=new PriorityQueue<>();
    public ParkingFloors(int floorNo, int slots) {
        this.floorNo = floorNo;
        this.slots = slots;
        this.availableSlots=new int[slots];
    }
    public int available(){
        for (int i=0;i<availableSlots.length;i++){
            if(availableSlots[i]==0){
                availableSlots[i]=1;
                return i;
            }

        }
        return -1;
    }
    public boolean isAvailable(){
        for (int i=0;i<availableSlots.length;i++){
            if(availableSlots[i]==0){
                availableSlots[i]=1;
                return true;
            }

        }
        return false;
    }
    public int waitingTime(){
        if(queue.peek()==null){
            return 0;
        }

        return queue.peek();
    }
}
