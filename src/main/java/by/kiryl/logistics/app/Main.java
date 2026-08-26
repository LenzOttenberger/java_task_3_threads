package by.kiryl.logistics.app;

import by.kiryl.logistics.base.LogisticBase;
import by.kiryl.logistics.io.TrucksConfigReader;
import by.kiryl.logistics.thread.TruckThread;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {
        List<Boolean> flags = TrucksConfigReader.loadTruckFlags("trucks.txt");
        LogisticBase base = LogisticBase.instance();

        List<Callable<String>> tasks = new ArrayList<>();
        for (Boolean isPerishable : flags) {
            tasks.add(new TruckThread(isPerishable, base));
        }

        ExecutorService executor = Executors.newFixedThreadPool(flags.size());
        List<Future<String>> results = executor.invokeAll(tasks);

        for (Future<String> f : results) {
            System.out.println(f.get());
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }
}
