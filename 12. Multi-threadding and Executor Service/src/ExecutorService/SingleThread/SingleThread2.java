package ExecutorService.SingleThread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThread2 implements Runnable{
    private final char targetChar;

    SingleThread2(char targetChar){
        this.targetChar= targetChar;
    }

    @Override
    public void run() {
        for (int i = 1; i <=1000 ; i++) {
            System.out.printf("%d%c ,",i,targetChar);
        }
        System.out.printf("\n%c task is done\n",targetChar);
    }

    public static void main(String[] args) {
        ExecutorService service = Executors.newSingleThreadExecutor();

        SingleThread2 task1 = new SingleThread2('*');
        SingleThread2 task2 = new SingleThread2('#');

        service.submit(task1); //use submit() in place of start()
        service.submit(task2);

        service.shutdown();  //use shutdown() as thread does not die automatically here they have to shut down manually.

    }
}
/*
 When you call Executors.newSingleThreadExecutor(), you get back an
 ExecutorService that's specifically designed to manage a single worker thread.
 Think of it as a supervisor with only one employee. This single employee
 handles all the tasks you give them, one at a time. This guarantees that
 all tasks are executed sequentially in the exact order they were submitted,
 which is crucial for operations where order matters.

 Under the hood, this method is a static factory method from the Executors
 utility class. It's a convenient way to create a pre-configured
 ThreadPoolExecutor without you needing to worry about the nitty-gritty
 details of its setup. The object you interact with is the ExecutorService,
 but it's the underlying single-threaded ThreadPoolExecutor that's doing all
 the work.

 Understanding submit() and shutdown()
 service.submit(task): This method adds your task (a Runnable or Callable object)
 to the executor's internal queue. Since there's only one worker thread, the
 tasks are processed in a "first-in, first-out" manner. While the first task is
 running, any subsequent tasks simply wait in the queue for their turn.

 service.shutdown(): This is a critical step for a graceful exit. Calling
 shutdown() tells the ExecutorService to stop accepting any new tasks.
 However, it will not interrupt any tasks that are currently running or
 waiting in the queue. Instead, it allows them to complete their execution
 normally. Once all tasks are finished, the single worker thread terminates,
 and the executor's resources are released. Without this call, the program
 might hang indefinitely, as the worker thread would remain active, waiting
 for more tasks to be submitted.
 */