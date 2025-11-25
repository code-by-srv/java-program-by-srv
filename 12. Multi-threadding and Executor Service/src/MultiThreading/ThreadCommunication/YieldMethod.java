package MultiThreading.ThreadCommunication;

public class YieldMethod extends Thread{
    private final char targetChar;
    public YieldMethod(char targetChar){
        this.targetChar=targetChar;
    }

    @Override
    public void run() {
        for (int i = 1; i <=2000; i++) {
            System.out.printf("%d%c ,",i,targetChar);

            // Occasionally yield to give other threads a chance
            if (i % 50 == 0) {
                Thread.yield();
            }
        }
        System.out.printf("\n%c tak is done\n",targetChar);
    }

    public static void main(String[] args) throws InterruptedException {
        YieldMethod t1 = new YieldMethod('*');
        YieldMethod t2 = new YieldMethod('#');

        t1.start();
        t2.start();
    }
}
/*
 yield() is static, not per-thread so Thread.yield() is a static method.
 Calling t1.yield(); doesn’t mean "t1 yields". It actually means the currently
 running thread (main thread here) yields. So in your code, main is yielding,
 not t1.
 Here we are not using join() method so both t1 and t2 can run concurrently.
Every 50 iterations, the current thread suggests to the scheduler: "Hey, I’m
willing to pause and let another thread run".
But yield() is just a hint to the scheduler → it may or may not actually switch.
 */