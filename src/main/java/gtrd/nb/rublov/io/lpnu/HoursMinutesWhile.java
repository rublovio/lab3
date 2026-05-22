package gtrd.nb.rublov.io.lpnu;

public final class HoursMinutesWhile {
    private HoursMinutesWhile() {
    }

    public static void print() {
        System.out.println();
        System.out.println("3. Виведення годин і хвилин через цикл while");

        var hour = 0;
        while (hour <= 2) {
            var minute = 0;
            while (minute < 60) {
                System.out.printf("%d h %d min%n", hour, minute);
                minute++;
            }
            hour++;
        }
    }
}
