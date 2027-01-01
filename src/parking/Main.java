package parking;

public class Main {
    public static void main(String[] args){
        ParkingLot parkingLot = new ParkingLot(1,1);

        Ticket car = parkingLot.park(VehicleType.CAR);
        System.out.println("Car parked at spot " + car.spot().number());

        try{
           parkingLot.park(VehicleType.CAR);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("Pay Rs " + parkingLot.leave(car, 3));
        System.out.println("Next car gets spot " + parkingLot.park(VehicleType.CAR).spot().number());

    }
}
