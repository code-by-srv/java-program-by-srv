 class TrafficSignalThread extends Thread {
    private final String signal;

    TrafficSignalThread(String signal){
        this.signal=signal;
    }

     @Override
     public void run() {
         System.out.printf("Traffic signal is %s\n",signal);
         try {
             Thread.sleep(5000);
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }
     }

     public static void main(String[] args) throws InterruptedException {
        TrafficSignalThread t1 = new TrafficSignalThread("RED");
         TrafficSignalThread t2 = new TrafficSignalThread("YELLOW");
         TrafficSignalThread t3 = new TrafficSignalThread("GREEN");

         t1.start();
         t1.join();
         t2.start();
         t2.join();
         t3.start();
     }
 }
