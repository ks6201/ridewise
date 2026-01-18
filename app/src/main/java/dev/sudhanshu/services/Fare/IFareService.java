package dev.sudhanshu.services.Fare;

import dev.sudhanshu.entities.Ride;

public interface IFareService<FareCalculationStratergy> {
    double calculateFare(Ride ride);
    void updateFareCalculationStratergy(FareCalculationStratergy stratergy);
}
