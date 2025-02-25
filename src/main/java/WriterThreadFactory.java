import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class WriterThreadFactory implements ThreadFactory {

    private static final AtomicInteger id = new AtomicInteger(1);

    @Override
    public Thread newThread(Runnable r) {
        return new Thread(r, "Писатель №" + id.getAndIncrement());
    }

}
