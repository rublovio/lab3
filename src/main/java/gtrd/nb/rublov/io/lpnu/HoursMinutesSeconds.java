package gtrd.nb.rublov.io.lpnu;

public final class HoursMinutesSeconds {
    private HoursMinutesSeconds() {
    }

    public static void print() {
        System.out.println();
        System.out.println("4. Виведення годин, хвилин і секунд");

        for (var hour = 0; hour <= 2; hour++) {
            for (var value = 0; value < 60; value++) {
                System.out.printf("%d h %d min %d sec%n", hour, value, value);
            }
        }
    }
}
