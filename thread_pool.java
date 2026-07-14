import java.util.concurrent.*;

public class thread_pool {

    private final static ExecutorService executor = Executors.newFixedThreadPool(10);

    public static void sendMail(int taskId) {

        System.out.println("Submitting Task " + taskId + " at " + System.currentTimeMillis());

        executor.submit(() -> {

            long start = System.currentTimeMillis();

            System.out.println(
                "Task " + taskId +
                " STARTED on " + Thread.currentThread().getName() +
                " at " + start
            );

            try {
                Thread.sleep(5000);

                long end = System.currentTimeMillis();

                System.out.println(
                    "Task " + taskId +
                    " COMPLETED on " + Thread.currentThread().getName() +
                    " at " + end +
                    " | Duration: " + (end - start) + " ms"
                );

            } catch (Exception e) {
                e.printStackTrace();
            }

        });
    }

    public static void main(String[] args) {

        long globalStart = System.currentTimeMillis();

        for (int i = 1; i <= 25; i++) {
            sendMail(i);
        }

        executor.shutdown();

        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (Exception e) {
            e.printStackTrace();
        }

        long globalEnd = System.currentTimeMillis();

        System.out.println("ALL TASKS COMPLETED in " + (globalEnd - globalStart) + " ms");
    }
}