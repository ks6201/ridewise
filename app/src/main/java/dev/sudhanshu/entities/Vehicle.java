package dev.sudhanshu.entities;

import dev.sudhanshu.libs.Copyable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle implements Copyable<Vehicle> {
    private String name;
    private String licensePlate;
    private VehicleType vehicleType;

    private Vehicle(Vehicle other) {
        this.name = other.name;
        this.licensePlate = other.licensePlate;
        this.vehicleType = other.vehicleType;
    }

    @Override
    public Vehicle copy() {
        var vechicle = new Vehicle(this);
        return vechicle;
    }

    public boolean equals(Vehicle other) {
        return this.licensePlate.equals(other.licensePlate);
    }
}
