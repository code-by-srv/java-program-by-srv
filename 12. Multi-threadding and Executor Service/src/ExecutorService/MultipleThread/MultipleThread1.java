package ExecutorService.MultipleThread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultipleThread1 extends Thread{
    private final char targetChar;

    MultipleThread1(char targetChar){
        this.targetChar=targetChar;
    }

    @Override
    public void run() {
        for (int i = 1; i <=100 ; i++) {
            System.out.printf("%d%c ,",i,targetChar);
        }
        System.out.printf("\n%s-%c task is done\n",Thread.currentThread().getName(),
                targetChar);
    }

    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(3);

        MultipleThread1 task1 = new MultipleThread1('*');
        MultipleThread1 task2 = new MultipleThread1('$');
        MultipleThread1 task3 = new MultipleThread1('#');

        service.submit(task1);
        service.submit(task2);
        service.submit(task3);

        service.shutdown();
    }
}
/*
 Here three tasks are executed by three thread in concurrent manner. if we have
 3 tasks but only 2 threads to execute then one thread will execute 2 threads
 and another thread will execute one thread.
 */
