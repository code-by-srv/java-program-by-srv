 class JoinThread extends Thread{
    private final int threadNumber;

    JoinThread(int threadNumber){
        this.threadNumber=threadNumber;
    }

     @Override
     public void run() {
         System.out.printf("%s Thread starting-%d\n",
                 Thread.currentThread().getName(),threadNumber);

         try {
             Thread.sleep(5000);
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }

         System.out.printf("%s Thread ended-%d\n",Thread.
                 currentThread().getName(),threadNumber);
     }

     public static void main(String[] args) throws InterruptedException {
         JoinThread t1 = new JoinThread(1);
         JoinThread t2 = new JoinThread(2);
         JoinThread t3 = new JoinThread(3);

         t1.start();
         t1.join();
         t2.start();
         t2.join();
         t3.start();

     }
 }
