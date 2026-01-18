package dev.sudhanshu.entities;

import dev.sudhanshu.libs.Copyable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideRequest implements Copyable<RideRequest> {
    private Location pickupLocation;
    private Location dropoffLocation;
    private VehicleType vehicleRequestType;

    private RideRequest(
        RideRequest other
    ) {
        this.vehicleRequestType = other.vehicleRequestType;
        this.pickupLocation = other.pickupLocation.copy();
        this.dropoffLocation = other.dropoffLocation.copy(); 
    }

    @Override
    public RideRequest copy() {
        return new RideRequest(this);
    }    
}
