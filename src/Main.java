import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = Future.apply(() -> {
            System.out.println("вычисление началось");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }

            System.out.println("вычисление завершено");

            return 1337;
        }, executor);

        System.out.println("завершено: " + future.isComplete());

        int result = future.await();

        System.out.println("результат: " + result);
        System.out.println("завершено: " + future.isComplete());

        executor.shutdown();
    }
}