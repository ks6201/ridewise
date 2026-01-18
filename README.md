# Ridewise

## Code Example
```java
    Vehicle vehicle = new Vehicle(
            "Toyota Corolla",
            "PL-012",
            VehicleType.CAR
    );

    Driver driver = new Driver(
            23,
            "John Doe",
            "0123456789",
            vehicle
    );

    Location driverLocation = new Location(
            "9th Street",
            37.7749,
            -122.4194
    );

    OnlineDriver onlineDriver = new OnlineDriver(driver, driverLocation);

    NearbyDriverAllocatorStrategy driverAllocatorStrategy =
            new NearbyDriverAllocatorStrategy();

    RideAllocatorService rideAllocatorService =
            new RideAllocatorService(driverAllocatorStrategy);

    rideAllocatorService.addDriver(onlineDriver);

    Passenger passenger = new Passenger(
            39,
            "Max Smith",
            "0987654331"
    );

    Location pickupLocation = new Location(
            "9th Street",
            37.7765,
            -122.4172
    );

    Location dropoffLocation = new Location(
            "22nd Street",
            37.6213,
            -122.3790
    );

    RideBuilder rideBuilder = new RideBuilder()
            .passenger(passenger)
            .pickupLocation(pickupLocation)
            .dropoffLocation(dropoffLocation)
            .rideStatus(RideStatus.REQUESTED)
            .vehicleRequestType(VehicleType.CAR)
            .paymentMethod(PaymentMethod.CASH);

    Ride ride = rideAllocatorService.allocate(rideBuilder);

    DistanceFareCalculationStrategy fareCalculationStrategy =
            new DistanceFareCalculationStrategy();

    FareService fareService = new FareService(fareCalculationStrategy);

    double fare = fareService.calculateFare(ride);

    System.out.println("The fare of your ride is: " + fare);
```