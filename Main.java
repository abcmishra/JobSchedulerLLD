import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        JobScheduler scheduler = new JobScheduler(2, 4);

        scheduler.schedule(() ->
                        System.out.println("Job 1 executed at " + System.currentTimeMillis()),
                2, TimeUnit.SECONDS
        );

        scheduler.schedule(() ->
                        System.out.println("Job 2 executed at " + System.currentTimeMillis()),
                4, TimeUnit.SECONDS
        );

        scheduler.schedule(() ->
                        System.out.println("Job 3 executed at " + System.currentTimeMillis()),
                1, TimeUnit.SECONDS
        );

        Thread.sleep(6000);
        scheduler.shutdown();
    }
}
