package parking;

public class Spot {
    private final int number;
    private final VehicleType vehicleType;
    private boolean taken;

    public Spot(int number, VehicleType vehicleType) {
        this.number = number;
        this.vehicleType = vehicleType;
    }

    public boolean fits(VehicleType wanted){
         return !taken && vehicleType == wanted;
    }

    public void take(){
        taken = true;
    }

    public void release(){
        taken = false;
    }

    public int number(){
        return number;
    }

}
