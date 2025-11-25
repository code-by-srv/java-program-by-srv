package MultiThreading.ExtendingThreadClass.MultipleClassMultipleThread2;

public class SecondTask extends Thread{
    @Override
    public void run() {
        // Second task
        for (int i = 1; i <=1000 ; i++) {
            System.out.printf("%d$ ",i);
        }
        System.out.printf("$%s task is completed",Thread.currentThread().getName());
    }
}
