package MultiThreading.ImplementRunnableInterface;

public class PrintTask implements Runnable{
    @Override
    public void run() {
        for (int i = 1; i <=200 ; i++) {
            System.out.printf("%d:%c ",i,targetChar);
        }
        System.out.printf("\n %c task done \n",targetChar);
    }
    private final char targetChar;

    public PrintTask(char targetChar) {
        this.targetChar = targetChar;
    }

    public static void main(String[] args) {
        PrintTask p1 = new PrintTask('*');
        Thread t1 = new Thread(p1);
        t1.start();

        PrintTask p2 = new PrintTask('$');
        Thread t2 = new Thread(p2);
        t2.start();
        
    }
}
/*
 The Runnable interface only provides the run() method, but to actually
 start a new thread we must call the start() method, which belongs to the
 Thread class. That’s why we create a Thread object and pass the Runnable
  instance to it, so that we can invoke start() method.
 */