package dev.sudhanshu.libs.IdGenerator;

public class RideIdGenerator {
    private static long idCounter = 1;

    public static String generate() {
        return String.format("RIDE%d", idCounter++);
    }
}
