import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            throw new IllegalArgumentException();
        }
        int n = Integer.parseInt(args[0]);

        BlockingQueue<String> queue = new LinkedBlockingQueue<>();

        ExecutorService writers = Executors.newFixedThreadPool(n, new WriterThreadFactory());
        ExecutorService readers = Executors.newFixedThreadPool(n, new ReaderThreadFactory());

        for (int i = 0; i < 50; i++) {
            writers.execute(new Writer(queue));
            readers.execute(new Reader(queue));
        }

        writers.shutdown();
        readers.shutdown();
    }
}