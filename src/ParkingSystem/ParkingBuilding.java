package ParkingSystem;

import java.util.ArrayList;

public class ParkingBuilding {
    ArrayList<ParkingFloors> FloorList=new ArrayList<>();
    public void SetFloor(int floorNo,int slots){
        ParkingFloors parkingFloors=new ParkingFloors(floorNo,slots);
        FloorList.add(parkingFloors);
    }
    public void availableSlots(){
        for(ParkingFloors floors:FloorList){
            floors.available();
        }
    }

    public boolean park(String s, String s1,String s2) {
            for (ParkingFloors floors:FloorList){
                if(floors.queue.size()<floors.availableSlots.length/2 ||(!floors.time.isEmpty() && floors.time.poll()<Integer.parseInt(s2))){
                    floors.queue.offer(Integer.parseInt(s1));
                    floors.time.offer(Integer.parseInt(s2)+Integer.parseInt(s1));
                    System.out.println("Slots books in floor "+ floors.floorNo +" for "+s);
                    return true;
                }
            }
            int min=1000;
            ParkingFloors floor=null;
            for (ParkingFloors floors:FloorList){
                if(floors.waitingTime()<min || (!floors.time.isEmpty() && floors.time.poll()<Integer.parseInt(s2))){
                    floor=floors;
                    min=floors.waitingTime();
                }
            }
            if(floor!=null) {
                floor.queue.poll();
            }
            else{
                return false;
            }
        return park(s, s1,s2);
    }
}
