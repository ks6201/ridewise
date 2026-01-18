package dev.sudhanshu.entities;

import lombok.Data;
import lombok.AllArgsConstructor;
import dev.sudhanshu.libs.Copyable;

@Data
// @NoArgsConstructor
@AllArgsConstructor
public class Location implements Copyable<Location> {
    private String name;
    private double latitude;
    private double longitude;

    private Location(Location other) {
        this.name = other.name;
        this.latitude = other.latitude;
        this.longitude = other.longitude;
    }

    @Override
    public Location copy() {
        return new Location(this);
    }
}
