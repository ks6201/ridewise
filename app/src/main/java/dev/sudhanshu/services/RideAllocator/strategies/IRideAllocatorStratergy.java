package dev.sudhanshu.services.RideAllocator.strategies;

import java.util.List;
import java.util.Optional;

import dev.sudhanshu.entities.OnlineDriver;
import dev.sudhanshu.entities.RideRequest;

public interface IRideAllocatorStratergy {
    Optional<OnlineDriver> find(RideRequest rideRequest, List<OnlineDriver> drivers);
}
