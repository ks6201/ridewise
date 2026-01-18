package dev.sudhanshu.exceptions;

public class DriverNotFoundException extends RuntimeException {

    public DriverNotFoundException() {
        super("No available driver found nearby");
    }

    public DriverNotFoundException(String message) {
        super(message);
    }
}
