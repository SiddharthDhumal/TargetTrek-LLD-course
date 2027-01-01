package parking;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private final List<Spot> spots = new ArrayList<>();

    public ParkingLot(int bikeSpots,int carSpots){
        for(int i=0;i<bikeSpots;i++){
            spots.add(new Spot(spots.size()+1,VehicleType.BIKE));
        }

        for(int i=0;i<carSpots;i++){
            spots.add(new Spot(spots.size()+1,VehicleType.CAR));
        }
    }

    public Ticket park(VehicleType vehicleType){
        for(Spot spot:spots){
            if(spot.fits(vehicleType)){
                spot.take();
                return new Ticket(spot,vehicleType);
            }
        }

        throw new IllegalStateException("No free spot for a " + vehicleType);
    }

    public int leave(Ticket ticket,int hours){
        ticket.spot().release();
        return ticket.vehicleType().priceFor(hours);
    }

}

