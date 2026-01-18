package dev.sudhanshu.services.Fare.stratergies;

import dev.sudhanshu.entities.Ride;

public interface IFareCalculationStratergy {
    double calculate(Ride ride);
}
