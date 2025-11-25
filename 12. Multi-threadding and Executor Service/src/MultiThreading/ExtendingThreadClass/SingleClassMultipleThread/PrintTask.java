package MultiThreading.ExtendingThreadClass.SingleClassMultipleThread;

public class PrintTask extends Thread{
    @Override
    public void run() {
        for (int i = 1; i <=20 ; i++) {
            System.out.printf("%d : %c",i,targetChar);
        }
        System.out.printf("\n %c task done\n",targetChar);
    }
    private final char targetChar;

    public PrintTask(char targetChar){
        this.targetChar=targetChar;
    }

    public static void main(String[] args) {
        PrintTask t1 = new PrintTask('*');
        t1.start();
        PrintTask t2 = new PrintTask('$');
        t2.start();
        PrintTask t3 = new PrintTask('#');
        t3.start();
    }
}
/*
 You don’t have to write many classes to create multiple threads. You can
 use just one class and create several objects of it. Each object can take
 different arguments, and when you start them, they will run as separate
 threads.
 */