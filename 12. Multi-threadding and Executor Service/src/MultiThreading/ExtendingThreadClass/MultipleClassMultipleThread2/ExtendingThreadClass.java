package MultiThreading.ExtendingThreadClass.MultipleClassMultipleThread2;

public class ExtendingThreadClass {
    public static void main(String[] args) {

        // Create object of each class
        FirstTask t1 = new FirstTask();
        SecondTask t2 = new SecondTask();
        ThirdTask t3 = new ThirdTask();

        // Start the thread using start() method
        System.out.println("\n Starting first thread");
        t1.start();
        System.out.println("\n Starting second thread");
        t2.start();
        System.out.println("\n Starting third thread");
        t3.start();

        System.out.printf("%s ",Thread.currentThread().getName());
    }
}
/*
 "In multithreading, it is not possible to predict which thread will execute
 first or the exact sequence in which threads will run. This is because thread
 scheduling is managed by the JVM in coordination with the underlying operating
 system. Factors such as CPU availability, thread priorities, scheduling policies,
  and the system’s workload at runtime all influence the execution order. As a
  result, thread execution is inherently non-deterministic and can vary across
  different runs of the same program."
 */