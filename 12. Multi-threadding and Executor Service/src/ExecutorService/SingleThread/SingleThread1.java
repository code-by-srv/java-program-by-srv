package ExecutorService.SingleThread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThread1 extends Thread{
    private final char targetChar;

    SingleThread1(char targetChar){
        this.targetChar=targetChar;
    }

    @Override
    public void run() {
        for (int i = 1; i <=1000 ; i++) {
            System.out.printf("%d%c ,",i,targetChar);
        }
        System.out.printf("\n%c tak is done\n",targetChar);
    }

    public static void main(String[] args) {
        ExecutorService service = Executors.newSingleThreadExecutor();

        SingleThread1 task1 = new SingleThread1('*');
        SingleThread1 task2 = new SingleThread1('#');

        service.submit(task1);     //task1 and task2 are Thread objects.
        service.submit(task2);

        service.shutdown();
    }
}
/*

  A new single-threaded thread pool (an ExecutorService with exactly one worker
 thread) is created using Executors.newSingleThreadExecutor() and its reference
 is stored in service variable.
 If you call Executors.newSingleThreadExecutor(), it will give you an
 ExecutorService reference backed by a thread pool with exactly one worker
 thread.
 */