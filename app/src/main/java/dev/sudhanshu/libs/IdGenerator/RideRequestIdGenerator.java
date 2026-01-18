package dev.sudhanshu.libs.IdGenerator;

public class RideRequestIdGenerator {
    private static long idCounter = 1;

    public static String generate() {
        return String.format("RIDEREQ%d", idCounter++);
    }
}
