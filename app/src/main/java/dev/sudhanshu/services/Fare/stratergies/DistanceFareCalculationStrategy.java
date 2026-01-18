package dev.sudhanshu.services.Fare.stratergies;

import java.math.BigDecimal;
import java.math.RoundingMode;

import dev.sudhanshu.entities.Location;
import dev.sudhanshu.entities.Ride;
import dev.sudhanshu.libs.Haversine;

public class DistanceFareCalculationStrategy implements IFareCalculationStratergy {
    private double PER_KM_CHARGE = 5.0;

    @Override
    public double calculate(Ride ride) {
        Location dropoff = ride.getDropoffLocation();
        Location pickup = ride.getPickupLocation();
        
        double distance = Haversine.calculate(
                pickup.getLatitude(),
                pickup.getLongitude(),
                dropoff.getLatitude(),
                dropoff.getLongitude()
        );

        double fare = distance * PER_KM_CHARGE;

        return BigDecimal.valueOf(fare)
            .setScale(2, RoundingMode.HALF_UP)
            .doubleValue();
    }

}
