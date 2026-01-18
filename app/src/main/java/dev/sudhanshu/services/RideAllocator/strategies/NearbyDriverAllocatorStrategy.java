package dev.sudhanshu.services.RideAllocator.strategies;

import java.util.List;
import java.util.Optional;

import dev.sudhanshu.entities.Location;
import dev.sudhanshu.entities.OnlineDriver;
import dev.sudhanshu.entities.RideRequest;
import dev.sudhanshu.libs.Haversine;

public class NearbyDriverAllocatorStrategy implements IRideAllocatorStratergy {
    private static final double NEARBY_THRESHOLD_KM = 5.0;

    @Override
    public Optional<OnlineDriver> find(RideRequest rideRequest, List<OnlineDriver> drivers) {
        var pickupLocation = rideRequest.getPickupLocation();

        OnlineDriver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for (OnlineDriver driver : drivers) {
            Location driverLocation = driver.getCurrentLocation();

            double distance = Haversine.calculate(
                pickupLocation.getLatitude(),
                pickupLocation.getLongitude(),
                driverLocation.getLatitude(),
                driverLocation.getLongitude()
            );

            if (
                (distance <= NEARBY_THRESHOLD_KM && distance < minDistance) && 
                rideRequest.getVehicleRequestType().equals(driver.getVehicle().getVehicleType())
            ) {
                minDistance = distance;
                nearestDriver = driver;
            }
        }

        return Optional.ofNullable(nearestDriver);
    }

}
