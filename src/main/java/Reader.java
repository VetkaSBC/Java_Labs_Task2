import java.util.concurrent.BlockingQueue;

public class Reader implements Runnable {

    private final BlockingQueue<String> queue;

    public Reader(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1500);
            String message = queue.take();
            System.out.println(Thread.currentThread().getName() + " прочитал: " + message);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
