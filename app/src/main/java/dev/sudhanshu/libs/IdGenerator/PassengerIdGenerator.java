package dev.sudhanshu.libs.IdGenerator;

public class PassengerIdGenerator {
    private static long idCounter = 1;

    public static String generate() {
        return String.format("PASSENGER%d", idCounter++);
    }
}
