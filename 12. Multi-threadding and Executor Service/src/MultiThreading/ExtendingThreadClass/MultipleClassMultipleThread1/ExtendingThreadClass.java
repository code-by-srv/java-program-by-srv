package MultiThreading.ExtendingThreadClass.MultipleClassMultipleThread1;

public class ExtendingThreadClass {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        // Create object of each class containing a thread.
        FirstTask t1 = new FirstTask();
        SecondTask t2 = new SecondTask();
        ThirdTask t3 = new ThirdTask();

        // Start the thread using start() method of Thread class.
        System.out.println("\n Starting first thread");
         t1.start();
        System.out.println("\n Starting second thread");
         t2.start();
        System.out.println("\n Starting third thread");
         t3.start();

        long endTime = System.currentTimeMillis();
        System.out.printf("Total time taken: %d",(endTime-startTime));
    }
}

/*
 "Total time taken" gets printed before the threads finish execution because
 the main thread does not wait for t1, t2, and t3 to complete. Calling start()
 only schedules the threads for execution, while the main thread immediately
 continues and prints the message. Meanwhile, all three threads are still
 running in the background.
 */

