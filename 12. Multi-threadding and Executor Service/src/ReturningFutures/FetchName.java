package ReturningFutures;

import java.util.concurrent.*;

public class FetchName implements Callable<String> {
    private final String name;

    FetchName(String name){
        this.name=name;
    }

    @Override
    public String call() throws Exception {
        System.out.printf("\n Getting full name of %s from server",name);
        return name + " Bhartiya";
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(4);

        // Create callable tasks
        FetchName task1 = new FetchName("Ram");
        FetchName task2 = new FetchName("Shyam");
        FetchName task3 = new FetchName("Krishna");
        FetchName task4 = new FetchName("Vishnu");

        // Submit callable tasks
        Future<String> name1 = service.submit(task1);
        Future<String> name2 = service.submit(task2);
        Future<String> name3 = service.submit(task3);
        Future<String> name4 = service.submit(task4);

        // Get result from the future
        System.out.printf("\nFull name is: %s\n",name1.get());
        System.out.printf("Full name is: %s\n ",name2.get());
        System.out.printf("Full name is: %s\n ",name3.get());
        System.out.printf("Full name is: %s\n ",name4.get());

        service.shutdown();

    }
}
