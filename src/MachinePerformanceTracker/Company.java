package MachinePerformanceTracker;

import java.util.ArrayList;
import java.util.Scanner;

public class Company {
    private int machineNo=0;
    ArrayList<Machine> machines=new ArrayList<>();
    Scanner sc=new Scanner(System.in);

    public Company() {
        while(true){
            System.out.println("Select the choice");
            System.out.println("1.Add Machine");
            System.out.println("2.Update Machine");

            System.out.println("3.List Machine");
            int num=sc.nextInt();
            switch (num){
                case 1:
                    addMachine();
                    break;
                case 2:
                    updateMachine();
                    break;
                case 3:
                    listMachine();
                    break;
                default:
                    System.out.println("invalid choice");
            }
        }
    }

    public void addMachine(){
        System.out.println("Enter the temperature");
        int temp =sc.nextInt() ;

        System.out.println("Enter the vibration");
        int vibration = sc.nextInt();

        System.out.println("Enter the hours of work");
        int hoursOfWork=sc.nextInt();
        Machine machine = new Machine(machineNo++,temp,vibration,hoursOfWork);
        machines.add(machine);
    }
    public void updateMachine(){

        System.out.println("Enter the id");
        int id = sc.nextInt();

        System.out.println("Enter the temperature");
        int temperature=sc.nextInt();

        System.out.println("Enter the vibration");
        int vibration =sc.nextInt();

        System.out.println("Enter the hours of work");
        int hoursOfWork=sc.nextInt();
        Machine temp=null;
        for(Machine mach:machines){
            if(mach.getMachineId()==id){
                temp=mach;
            }
        }
        if(temp==null){
            System.out.println("Machine not Found");
            return;
        }
        else{
            temp.setHoursOfWork(hoursOfWork);
            temp.setTemperature(temperature);
            temp.setVibration(vibration);
        }

    }
    public void listMachine(){
        for(Machine mach:machines){
            System.out.println(mach);
        }
    }
}
