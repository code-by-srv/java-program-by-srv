package ExecutorService.MultipleThread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultipleThread2 implements Runnable{
    private final char targetChar;

    MultipleThread2(char targetChar){
        this.targetChar=targetChar;
    }

    @Override
    public void run() {
        for (int i = 1; i <=200 ; i++) {
            System.out.printf("%s%c ,",i,targetChar);
        }
        System.out.printf("\n%s-%c tak is done\n",Thread.currentThread().getName()
                                                  ,targetChar);
    }

    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(2);

        MultipleThread2 tak1 = new MultipleThread2('*');
        MultipleThread2 tak2 = new MultipleThread2('$');
        MultipleThread2 tak3 = new MultipleThread2('#');

        service.submit(tak1);
        service.submit(tak2);
        service.submit(tak3);

        service.shutdown();
    }
}
/*
 here 2 thread is handling 3 tak so one thread will execute two tasks and
 another thread will execute one task.
 */