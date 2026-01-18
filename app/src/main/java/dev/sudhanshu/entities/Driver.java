package dev.sudhanshu.entities;

import dev.sudhanshu.libs.Copyable;
import dev.sudhanshu.libs.IdGenerator.DriverIdGenetor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Driver extends Person implements Copyable<Driver> {
    private Vehicle vehicle;
    private String driverId = DriverIdGenetor.generate();

    public Driver(
        int age,
        String name,
        String phone,
        Vehicle vehicle
    ) {
        super(age, name, phone);
        this.vehicle = vehicle;
    }

    private Driver(Driver other) {
        this.driverId = other.driverId;
        this.setAge(other.getAge());
        this.setName(other.getName());        
        this.setPhone(other.getPhone());
        this.vehicle = other.vehicle.copy();   
    }

    @Override
    public Driver copy() {
        return new Driver(this);
    }
}
