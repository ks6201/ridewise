package dev.sudhanshu.entities;

import dev.sudhanshu.libs.Copyable;
import dev.sudhanshu.libs.IdGenerator.PassengerIdGenerator;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Passenger extends Person implements Copyable<Passenger> {
    private String passengerId = PassengerIdGenerator.generate();

    public Passenger(
        int age,
        String name,
        String phone
    ) {
        super(age, name, phone);
    }

    private Passenger(Passenger other) {
        this.passengerId = other.passengerId;
        this.setAge(other.getAge());
        this.setName(other.getName());
        this.setPhone(other.getPhone());
    }

    @Override
    public Passenger copy() {
        return new Passenger(this);
    }

    public boolean equals(Passenger other) {
        return this.passengerId.equals(other.passengerId);
    }
}
