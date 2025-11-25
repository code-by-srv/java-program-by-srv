package MultiThreading.SynchronizedKeyword;

public class Counter {
    private int count = 0;

    public synchronized void increment(){
        count++;
    }
    public int getCount(){
        return count;
    }
}
/*
 If we write synchronized keyword in increment() method then only one thread
 can get access of this method at a time.
 */