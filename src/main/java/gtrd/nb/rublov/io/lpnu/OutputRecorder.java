package gtrd.nb.rublov.io.lpnu;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

public final class OutputRecorder implements AutoCloseable {
    private final Path path;
    private final PrintStream original;
    private final PrintStream redirected;

    private OutputRecorder(Path path, PrintStream original, PrintStream redirected) {
        this.path = path;
        this.original = original;
        this.redirected = redirected;
    }

    public static OutputRecorder start(Path path) throws IOException {
        Objects.requireNonNull(path, "path");

        var parent = path.toAbsolutePath().getParent();
        if (parent != null) Files.createDirectories(parent);

        var original = System.out;
        var file = Files.newOutputStream(
                path,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE
        );
        var redirected = new PrintStream(new TeeOutput(original, file), true, StandardCharsets.UTF_8);
        System.setOut(redirected);
        return new OutputRecorder(path, original, redirected);
    }

    public Path path() {
        return path;
    }

    @Override
    public void close() {
        redirected.flush();
        System.setOut(original);
        redirected.close();
    }

    private static final class TeeOutput extends OutputStream {
        private final OutputStream console;
        private final OutputStream file;

        private TeeOutput(OutputStream console, OutputStream file) {
            this.console = console;
            this.file = file;
        }

        @Override
        public void write(int value) throws IOException {
            console.write(value);
            file.write(value);
        }

        @Override
        public void write(byte[] buffer, int offset, int length) throws IOException {
            console.write(buffer, offset, length);
            file.write(buffer, offset, length);
        }

        @Override
        public void flush() throws IOException {
            console.flush();
            file.flush();
        }

        @Override
        public void close() throws IOException {
            file.close();
            console.flush();
        }
    }
}
