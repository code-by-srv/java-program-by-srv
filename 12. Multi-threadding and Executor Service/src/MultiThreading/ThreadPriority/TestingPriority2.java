package MultiThreading.ThreadPriority;

public class TestingPriority2 extends Thread{
    @Override
    public void run() {
        for (int i = 1; i <=1000 ; i++) {
            System.out.printf("%d : %c",i,targetChar);
        }
        System.out.printf("\n%c task is done\n",targetChar);
    }

    private final char targetChar;
     public TestingPriority2(char targetChar){
         this.targetChar=targetChar;
     }

    public static void main(String[] args) {
        TestingPriority2 t1 = new TestingPriority2('*');
        t1.setPriority(Thread.MIN_PRIORITY);  //priority level=1
        t1.start();
        TestingPriority2 t2 = new TestingPriority2('$');
        t2.setPriority(Thread.NORM_PRIORITY); //priority level=5
        t2.start();
        TestingPriority2 t3 = new TestingPriority2('#');
        t3.setPriority(Thread.MAX_PRIORITY); //priority level=10
        t3.start();
    }
}
