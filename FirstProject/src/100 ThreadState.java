 class ThreadState extends Thread{
     @Override
     public void run() {
         try {
             Thread.sleep(8000);
             System.out.printf("from inside run %s\n",getState());

         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }
     }

     public static void main(String[] args) throws InterruptedException {
         ThreadState t1 = new ThreadState();
         System.out.printf("created the thread %s\n",t1.getState());
         t1.start();
         t1.join();
         System.out.printf("Thread finished %s",t1.getState());
     }
 }
