package NeedOfMultiThreading;

public class NeedOfMultiThreading {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        //First task
        for (int i = 1; i <=1000 ; i++) {
            System.out.printf("%d* ",i);
        }
        System.out.println("\n * task complete");
        //Second task
        for (int i = 1; i <=1000 ; i++) {
            System.out.printf("%d$ ",i);
        }
        System.out.println("\n $ task complete");
        //Third task
        for (int i = 1; i <=1000 ; i++) {
            System.out.printf("%d# ",i);
        }
        System.out.println("\n # task complete");

        long endTime = System.currentTimeMillis();
        System.out.printf("Total time taken: %d ",(endTime-startTime));
    }
}
/*
 All three tasks are executed in main thread (main method) so it is a single thread
 program, means first task is completed then second task is completed
 then third task is completed.
 In single thread program, JVM will execute tasks one by one without dividing
 the task, this is why multi threading is needed.
 */