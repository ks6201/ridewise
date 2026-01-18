package dev.sudhanshu.entities;

import dev.sudhanshu.libs.Copyable;
import dev.sudhanshu.libs.IdGenerator.RideIdGenerator;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
public class Ride implements Copyable<Ride> {
    private String rideId = RideIdGenerator.generate();
    private Location pickupLocation;
    private Location dropoffLocation;
    private VehicleType vehicleRequestType;
    private RideStatus rideStatus;
    private Driver driver;
    private Passenger passenger;
    private PaymentMethod paymentMethod;

    public Ride(
        Location pickupLocation,
        Location dropoffLocation,
        VehicleType vehicleRequestType,
        RideStatus rideStatus,
        Driver driver,
        Passenger passenger,
        PaymentMethod paymentMethod
    ) {
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.vehicleRequestType = vehicleRequestType;
        this.rideStatus = rideStatus;
        this.driver = driver;
        this.passenger = passenger;
        this.paymentMethod = paymentMethod;
    }
    
    private Ride(Ride other) {
        this.rideId = other.rideId;
        this.pickupLocation = other.pickupLocation;
        this.dropoffLocation = other.dropoffLocation;
        this.rideStatus = other.rideStatus;
        this.vehicleRequestType = other.vehicleRequestType;
        this.driver = other.driver.copy();
        this.passenger = other.passenger.copy();
        this.paymentMethod = other.paymentMethod;
    }

    @Override
    public Ride copy() {
        return new Ride(this);
    }

    public boolean equals(Ride other) {
        return this.rideId.equals(other.rideId);
    }

    @Getter
    @ToString
    public static class RideBuilder {

        private Location pickupLocation;
        private Location dropoffLocation;
        private VehicleType vehicleRequestType;
        private RideStatus rideStatus;
        private Driver driver;
        private Passenger passenger;
        private PaymentMethod paymentMethod;

        public RideBuilder pickupLocation(Location pickupLocation) {
            this.pickupLocation = pickupLocation;
            return this;
        }

        public RideBuilder dropoffLocation(Location dropoffLocation) {
            this.dropoffLocation = dropoffLocation;
            return this;
        }

        public RideBuilder vehicleRequestType(VehicleType vehicleRequestType) {
            this.vehicleRequestType = vehicleRequestType;
            return this;
        }

        public RideBuilder rideStatus(RideStatus rideStatus) {
            this.rideStatus = rideStatus;
            return this;
        }

        public RideBuilder driver(Driver driver) {
            this.driver = driver;
            return this;
        }

        public RideBuilder passenger(Passenger passenger) {
            this.passenger = passenger;
            return this;
        }

        public RideBuilder paymentMethod(PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public Ride build() {
            this.validate();

            return new Ride(
                pickupLocation,
                dropoffLocation,
                vehicleRequestType,
                rideStatus,
                driver,
                passenger,
                paymentMethod
            );
        }

        private void validate() {
            if (pickupLocation == null)
                throw new IllegalStateException("pickupLocation is required");
            if (dropoffLocation == null)
                throw new IllegalStateException("dropoffLocation is required");
            if (vehicleRequestType == null)
                throw new IllegalStateException("vehicleRequestType is required");
            if (rideStatus == null)
                throw new IllegalStateException("rideStatus is required");
            if (driver == null)
                throw new IllegalStateException("driver is required");
            if (passenger == null)
                throw new IllegalStateException("passenger is required");
            if (paymentMethod == null)
                throw new IllegalStateException("paymentMethod is required");
        }
    }

}
