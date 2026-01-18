package dev.sudhanshu.libs.IdGenerator;

public class DriverIdGenetor {
    private static long idCounter = 1;

    public static String generate() {
        return String.format("DRIVER%d", idCounter++);
    }
}
