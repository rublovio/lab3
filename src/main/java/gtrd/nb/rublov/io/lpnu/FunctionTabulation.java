package gtrd.nb.rublov.io.lpnu;

import java.util.Locale;
import java.util.Scanner;

public final class FunctionTabulation {
    private static final double START = 0.0;
    private static final double END = 4.0;
    private static final double STEP = 0.2;
    private static final int POINTS = (int) Math.round((END - START) / STEP) + 1;

    private FunctionTabulation() {
    }

    public static void print(Scanner input) {
        System.out.println();
        System.out.println("5. Табулювання функції для варіанту 10");
        System.out.println("f(x) = sqrt(x^3 + x + 1.5) / (x + 1)");
        System.out.println("Проміжок: [0; 4]");
        System.out.println("Крок: 0.2");

        System.out.print("Введіть нижню межу діапазону значень f(x): ");
        var lower = readDouble(input);
        System.out.println(format(lower));

        System.out.print("Введіть верхню межу діапазону значень f(x): ");
        var upper = readDouble(input);
        System.out.println(format(upper));

        var range = new ValueRange(lower, upper).normalized();
        printWithFor(range);
        printWithWhile(range);
    }

    private static void printWithFor(ValueRange range) {
        System.out.println();
        System.out.println("Табулювання через for:");

        var counter = 0;
        for (var index = 0; index < POINTS; index++) {
            var x = START + STEP * index;
            var y = function(x);
            var inside = range.contains(y);
            if (inside) counter++;
            printRow(x, y, inside);
        }

        printCounter(counter);
    }

    private static void printWithWhile(ValueRange range) {
        System.out.println();
        System.out.println("Табулювання через while:");

        var counter = 0;
        var index = 0;
        while (index < POINTS) {
            var x = START + STEP * index;
            var y = function(x);
            var inside = range.contains(y);
            if (inside) counter++;
            printRow(x, y, inside);
            index++;
        }

        printCounter(counter);
    }

    private static double function(double x) {
        return Math.sqrt(Math.pow(x, 3) + x + 1.5) / (x + 1.0);
    }

    private static double readDouble(Scanner input) {
        while (input.hasNext()) {
            var token = input.next().replace(',', '.');
            try {
                return Double.parseDouble(token);
            } catch (NumberFormatException ignored) {
                System.out.print("Введіть числове значення: ");
            }
        }
        throw new IllegalArgumentException("Не отримано числове значення з вхідного потоку");
    }

    private static void printRow(double x, double y, boolean inside) {
        System.out.printf(
                Locale.US,
                "x = %4.1f; f(x) = %9.6f; %s%n",
                x,
                y,
                inside ? "у діапазоні" : "поза діапазоном"
        );
    }

    private static void printCounter(int counter) {
        System.out.println("Кількість значень у діапазоні: " + counter);
        if (counter == 0) System.out.println("Значення функції у введеному діапазоні відсутні.");
    }

    private static String format(double value) {
        return String.format(Locale.US, "%.6f", value);
    }

    private record ValueRange(double lower, double upper) {
        private ValueRange normalized() {
            return lower <= upper ? this : new ValueRange(upper, lower);
        }

        private boolean contains(double value) {
            return value >= lower && value <= upper;
        }
    }
}
