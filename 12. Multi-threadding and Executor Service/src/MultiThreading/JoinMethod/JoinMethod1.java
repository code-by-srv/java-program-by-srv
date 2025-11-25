package MultiThreading.JoinMethod;

public class JoinMethod1 extends Thread{
    @Override
    public void run() {
        for (int i = 1; i <=10 ; i++) {
            System.out.printf("%d%s, ",i,targetChar);
        }
        System.out.printf("\n%s task done\n",targetChar);
    }

    private final char targetChar;

    public JoinMethod1(char targetChar){
        this.targetChar=targetChar;
    }

    public static void main(String[] args) throws InterruptedException {
        JoinMethod1 t1 = new JoinMethod1('*');
        t1.start();
        JoinMethod1 t2 = new JoinMethod1('$');
        t1.join();  //t2 will join main thread only after t1 thread finishes.
        t2.start();
        JoinMethod1 t3 = new JoinMethod1('#');
        t2.join();  //t3 will join main thread only after t2 thread finishes.
        t3.start();
    }
}
/*
 First t1 thread will execute completely then t2 thread will join t1 thread
 (and t2 thread will execute completely) after that t3 thread will join t2
 thread (and t3 thread will execute completely).
 Main thread consist of t1,t2 and t3 respectively.
 */
