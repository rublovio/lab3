package gtrd.nb.rublov.io.lpnu;

public final class PhraseRepetition {
    private static final String PHRASE = "Навчання програмуванню розвиває логічне мислення.";
    private static final int REPETITIONS = 50;

    private PhraseRepetition() {
    }

    public static void print() {
        System.out.println();
        System.out.println("1. Виведення фрази 50 разів через for та while");
        printWithFor();
        printWithWhile();
    }

    private static void printWithFor() {
        System.out.println("Цикл for:");
        for (var index = 1; index <= REPETITIONS; index++) {
            System.out.printf("for %02d: %s%n", index, PHRASE);
        }
        System.out.println("Кількість повторень через for: " + REPETITIONS);
    }

    private static void printWithWhile() {
        System.out.println("Цикл while:");
        var index = 1;
        while (index <= REPETITIONS) {
            System.out.printf("while %02d: %s%n", index, PHRASE);
            index++;
        }
        System.out.println("Кількість повторень через while: " + REPETITIONS);
    }
}
