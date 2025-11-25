package MultiThreading.SynchronizedKeyword;

public class TestingSynchronize {
    public static void main(String[] args) {
        Counter counter = new Counter();

        UpdaterThread t1 = new UpdaterThread(counter);
        UpdaterThread t2 = new UpdaterThread(counter);

        try {
            t1.start();
            t2.start();

            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted "+ e.getMessage());
        }
        System.out.println(counter.getCount());
    }
}

/*
 If we write synchronized keyword in increment() method then only one thread
 can get access of this method at a time.
 means thread-1 will count 1000 and update the counter and similarly thread-2
 will count 1000 and update so total count number will be 2000 each time.
 */
