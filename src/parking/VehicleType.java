package parking;

public enum VehicleType {
    BIKE(20), CAR(40);

    private final int ratePerHour;

     private VehicleType(int ratePerHour){
        this.ratePerHour = ratePerHour;
    }

    public int priceFor(int hours){
        return ratePerHour*hours;
    }
}
