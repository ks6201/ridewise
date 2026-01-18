package dev.sudhanshu.entities;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class OnlineDriver extends Driver {
    private Location currentLocation;
    private Queue<RideRequest> rideRequests = new ConcurrentLinkedQueue<>();

    public OnlineDriver(
        int age,
        String name,
        String phone,
        Vehicle vehicle,
        Location currentLocation
    ) {
        super(age, name, phone, vehicle);
        this.currentLocation = currentLocation;
    }
    
    public OnlineDriver(
        Driver driver,
        Location currentLocation
    ) {
        super(driver.getAge(), driver.getName(), driver.getPhone(), driver.getVehicle().copy());
        this.currentLocation = currentLocation;
    }
    
    private OnlineDriver(OnlineDriver other) {
        this.currentLocation = other.currentLocation;
        this.setAge(other.getAge());
        this.setName(other.getName());
        this.setPhone(other.getPhone());
        this.setVehicle(other.getVehicle());
    }

    public void addRideRequest(RideRequest req) {
        this.rideRequests.add(req);
    }

    public RideRequest pollRideRequest() {
        return this.rideRequests.poll();
    }

    @Override
    public OnlineDriver copy() {
        return new OnlineDriver(this);
    }
}
