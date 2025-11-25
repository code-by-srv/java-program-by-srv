package ReturningFutures;

import java.util.concurrent.*;

public class MyFutures implements Callable<String> {
    @Override
    public String call() throws Exception {
        return "I am the best";
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //Create a single threaded executor
        ExecutorService service = Executors.newSingleThreadExecutor();

        // create a callable task
        MyFutures task = new MyFutures();

        // Submit the callable task and get a Future (a handle for the result)
        Future<String> future =  service.submit(task);

        // Get the result from the Future
        String result = future.get();
        System.out.println(result);

        service.shutdown();
    }
}
/*
 Generally thread does not return anything as jvm runs "public void run() method"
 internally once we call start()  method on thread (as a Thread in Java is designed
 to execute a task concurrently, not to directly return a value).
 But if you expect thread to return some result then "Returning Futures" are
 used.
 */