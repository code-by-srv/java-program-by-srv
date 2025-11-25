package ExecutorService.MultipleThread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MultipleThread3 implements Runnable{
    private final char targetChar;

    MultipleThread3(char targetChar){
        this.targetChar=targetChar;
    }

    @Override
    public void run() {
        for (int i = 1; i <=200 ; i++) {
            System.out.printf("%d%c ,",i,targetChar);
        }
        System.out.printf("\n%s-%c tak is done\n",Thread.currentThread().getName()
                                                    ,targetChar);
    }

    public static void main(String[] args) throws InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(3);

        for (int i = 1; i <=8 ; i++) {
            MultipleThread3 task = new MultipleThread3((char) i);
            service.submit(task);
        }
        service.shutdown();

        if(!service.awaitTermination(10, TimeUnit.SECONDS)) {
            service.shutdown();
            System.out.println("Emergency shutdown triggered");
        }
    }
}
/*
 awaitTermination() method tells thread to end tasks in specific time and also
 specific time unit. it returns boolean (true or false) and this method throws
 exception which you can write in try catch or add exception to method signature.

 means we are telling thread to terminate the tasks within 10 second and
 once the task is completed or terminated(if task is very big) then call the
 shutdown() method to clear all the resources.
 */
