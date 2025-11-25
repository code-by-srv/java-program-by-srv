package MultiThreading.ThreadCommunication;

 class SleepMethod extends Thread{
     private final char targetChar;

     public SleepMethod(char targetChar){
         this.targetChar=targetChar;
     }

     @Override
     public void run() {
         for (int i = 1; i <=100 ; i++) {
             System.out.printf("%d%c ,",i,targetChar);
         }
         System.out.printf("\n%c task is done\n",targetChar);
     }

     public static void main(String[] args) throws InterruptedException {
         SleepMethod t1 = new SleepMethod('*');
         SleepMethod t2 = new SleepMethod('#');

         t1.start();
         Thread.sleep(5000); // pauses main thread, not t1 or t2.
         t2.start();


     }
 }
/*
 sleep is a static method of Thread class, it pauses the main thread for 5 sec.
 Thread.sleep(long millis) is a static method of the Thread class used to
 pause the execution of the current thread(i.e. main thread) for a specified
 amount of time. even if you write t1.sleep() or t2.sleep() so this will not
 put t1 or t2 thread to sleep but, it will put main thread in sleep.
 */