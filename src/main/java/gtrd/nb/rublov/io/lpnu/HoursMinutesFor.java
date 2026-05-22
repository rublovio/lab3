package gtrd.nb.rublov.io.lpnu;

public final class HoursMinutesFor {
    private HoursMinutesFor() {
    }

    public static void print() {
        System.out.println();
        System.out.println("2. Виведення годин і хвилин через цикл for");

        for (var hour = 0; hour <= 2; hour++) {
            for (var minute = 0; minute < 60; minute++) {
                System.out.printf("%d h %d min%n", hour, minute);
            }
        }
    }
}
