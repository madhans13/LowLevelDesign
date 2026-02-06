package MachinePerformanceTracker;

public class Machine {
    private int MachineId;
    private int Temperature;
    private int Vibration;
    private int HoursOfWork;


    public int getMachineId() {
        return MachineId;
    }

    public int getTemperature() {
        return Temperature;
    }

    public void setTemperature(int temperature) {
        Temperature = temperature;
    }

    public int getVibration() {
        return Vibration;
    }

    public void setVibration(int vibration) {
        Vibration = vibration;
    }

    public int getHoursOfWork() {
        return HoursOfWork;
    }

    public void setHoursOfWork(int hoursOfWork) {
        HoursOfWork = hoursOfWork;
    }

    public Machine(int machineId, int temperature, int vibration, int hoursOfWork) {
        MachineId = machineId;
        Temperature = temperature;
        Vibration = vibration;
        HoursOfWork = hoursOfWork;
    }

    @Override
    public String toString() {
        return "Machine{" +
                "MachineId=" + MachineId +
                ", Temperature=" + Temperature +
                ", Vibration=" + Vibration +
                ", HoursOfWork=" + HoursOfWork +
                '}';
    }
}
