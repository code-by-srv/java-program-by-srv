package MultiThreading.ThreadPriority;

public class TestingPriority1 extends Thread{
    @Override
    public void run() {
        for (int i = 1; i <=1000 ; i++) {
            System.out.printf("%d:%c",i,targetChar);
        }
        System.out.printf("\n%c task is done\n",targetChar);
    }
    private final char targetChar;

    public TestingPriority1(char targetChar){
        this.targetChar=targetChar;
    }

    public static void main(String[] args) {
        TestingPriority1 t1 = new TestingPriority1('*');
        t1.setPriority(10);
        t1.start();
        TestingPriority1 t2 = new TestingPriority1('$');
        t2.setPriority(2);
        t2.start();
        TestingPriority1 t3 = new TestingPriority1('#');
        t3.setPriority(8);
        t3.start();
    }
}
/*
 We can pass 1(i.e. low level priority for a thread) to 10(i.e. high level
 priority for a thread) in the argument of setPriority() method as per our
 priority requirement of threads.
 It is just a suggestion to the jvm to execute high priority thread first but
 jvm may or may not follow it(means order of the execution is not guaranteed).
 */