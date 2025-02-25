import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Writer implements Runnable {

    private final BlockingQueue<String> queue;
    private static final AtomicInteger num = new AtomicInteger(1);

    public Writer(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
            String message = "сообщение " + num.getAndIncrement();
            String fullMessage = message + " от писателя " + Thread.currentThread().getName();
            queue.put(fullMessage);
            System.out.println(Thread.currentThread().getName() + " записал: " + message);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
