package dev.sudhanshu.services.RideAllocator;

import dev.sudhanshu.entities.OnlineDriver;
import dev.sudhanshu.entities.Ride;
import dev.sudhanshu.entities.Ride.RideBuilder;

public interface IRideAllocatorService<AllocationStrategy> {
    void addDriver(OnlineDriver driver);
    Ride allocate(RideBuilder currentRide);
    void updateAllocationStrategy(AllocationStrategy strategy);
}