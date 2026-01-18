package dev.sudhanshu.services.Fare;

import dev.sudhanshu.entities.Ride;
import dev.sudhanshu.services.Fare.stratergies.IFareCalculationStratergy;

public class FareService implements IFareService<IFareCalculationStratergy> {

    private IFareCalculationStratergy fareCalculationStratergy;

    public FareService(
        IFareCalculationStratergy stratergy
    ) {
        this.fareCalculationStratergy = stratergy;
    }

    @Override
    public double calculateFare(Ride ride) {
        return this.fareCalculationStratergy.calculate(ride);
    }

    @Override
    public void updateFareCalculationStratergy(IFareCalculationStratergy stratergy) {
        this.fareCalculationStratergy = stratergy;
    }

}
