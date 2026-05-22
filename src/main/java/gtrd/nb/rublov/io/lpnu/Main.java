package gtrd.nb.rublov.io.lpnu;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.Scanner;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        try (var recorder = OutputRecorder.start(Path.of("logs", "system-out.txt"))) {
            runLaboratoryWork(new Scanner(System.in));
            System.out.println();
            System.out.println("Файл запису System.out: " + recorder.path().toAbsolutePath());
        } catch (IOException exception) {
            throw new UncheckedIOException("Не вдалося створити файл для запису System.out", exception);
        }
    }

    private static void runLaboratoryWork(Scanner input) {
        System.out.println("Лабораторна робота 3");
        System.out.println("Складання програм циклічної структури");
        System.out.println("Варіант 10");

        PhraseRepetition.print();
        HoursMinutesFor.print();
        HoursMinutesWhile.print();
        HoursMinutesSeconds.print();
        FunctionTabulation.print(input);
    }
}
