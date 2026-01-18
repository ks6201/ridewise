package dev.sudhanshu.services.RideAllocator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import dev.sudhanshu.entities.OnlineDriver;
import dev.sudhanshu.entities.Ride;
import dev.sudhanshu.entities.Ride.RideBuilder;
import dev.sudhanshu.entities.RideRequest;
import dev.sudhanshu.exceptions.DriverNotFoundException;
import dev.sudhanshu.services.RideAllocator.strategies.IRideAllocatorStratergy;
public class RideAllocatorService implements IRideAllocatorService<IRideAllocatorStratergy> {
    private IRideAllocatorStratergy rideRequestStratergy;
    private List<OnlineDriver> availableDriverPool = Collections.synchronizedList(new ArrayList<>());

    public RideAllocatorService(
        IRideAllocatorStratergy stratergy
    ) {
        this.rideRequestStratergy = stratergy;
    }

    @Override
    public Ride allocate(RideBuilder currentRide) {
        var rideReq = new RideRequest(
            currentRide.getPickupLocation(),
            currentRide.getDropoffLocation(),
            currentRide.getVehicleRequestType()
        );
        var driver = this.rideRequestStratergy.find(
            rideReq, 
            availableDriverPool
        );

        if(driver.isEmpty()) {
            throw new DriverNotFoundException();
        }

        currentRide.driver(driver.get());

        return currentRide.build();
    }

    @Override
    public void updateAllocationStrategy(IRideAllocatorStratergy strategy) {
        this.rideRequestStratergy = strategy;
    }

    @Override
    public void addDriver(OnlineDriver driver) {
        this.availableDriverPool.add(driver);
    }
}
