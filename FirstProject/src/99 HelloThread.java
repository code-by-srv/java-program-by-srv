 class HelloThread extends Thread{
    private final int threadNumber;

    HelloThread(int threadNumber){
        this.threadNumber=threadNumber;
    }

     @Override
     public void run() {
         for (int i = 0; i < 10; i++) {
             System.out.printf("(%d) Hello from thread-%d\n",i+1,threadNumber);
         }
     }

     public static void main(String[] args) {
         HelloThread t1 = new HelloThread(1);
         t1.start();
         HelloThread t2 = new HelloThread(2);
         t2.start();
     }
 }
