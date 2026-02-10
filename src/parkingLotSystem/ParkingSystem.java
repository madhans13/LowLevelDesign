package parkingLotSystem;

import java.util.ArrayList;

public class ParkingSystem {
    ArrayList<Floor> floors=new ArrayList<>();
    public ParkingSystem(int totalFloors,int slots){
        for (int i = 0; i < totalFloors; i++) {
            Floor floor=new Floor(slots,i);
            floors.add(floor);
        }
    }
    public void book(String vehicleNum,int time){
        int minWaitingTime=Integer.MAX_VALUE;
        Floor chosenFloor=null;
        ParkedVehicle vehicle=new ParkedVehicle(time,vehicleNum);
        for(Floor floor:floors){
            if(floor.available>0){
                if(floor.parkedVehicles.size() < floor.slots/2){
                    floor.parkedVehicles.offer(vehicle);
                    floor.available--;
                    System.out.println("Vehicle parked Successfully at floor "+ floor.floorNo);
                    return;
                }
                else{
                    int currentFloorWT=floor.parkedVehicles.peek().entryTime+3;
                    if(minWaitingTime>currentFloorWT){
                        minWaitingTime=currentFloorWT;
                        chosenFloor=floor;
                    }
                }
            }
        }
        if(chosenFloor!=null){
            chosenFloor.available--;
            System.out.println("Vehicle parked on floor "+ chosenFloor.floorNo);
            ParkedVehicle prevVehicle=chosenFloor.parkedVehicles.poll();
            vehicle.entryTime=prevVehicle.entryTime+3;
            chosenFloor.parkedVehicles.offer(vehicle);
        }
        else{
            System.out.println("No available Slots in parking lot");
        }
    }
}
