package MultiThreading.ThreadCommunication;

public class WaitMethod extends Thread {
    private final char targetChar;

    WaitMethod(char targetChar) {
        this.targetChar = targetChar;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.printf("%d%c ,", i, targetChar);
        }
        System.out.printf("\n%c task is done\n", targetChar);

        // notify main thread after finishing
        synchronized (this) {
            this.notify();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        WaitMethod t1 = new WaitMethod('*');
        WaitMethod t2 = new WaitMethod('#');

        synchronized (t1) {
            t1.start();
            t1.wait();  // main thread waits until t1 notifies
        }

        // Now t1 is done, start t2
        t2.start();
    }
}
/*
 The wait() method cannot be called directly on a Thread object. wait() is a
 method of Object, not Thread. It must be called inside a synchronized block on
 the object’s monitor.
 If you  want to use wait() in the main() method, you need to synchronize
 on the thread object (t1). But then the thread itself must call notify() when
 it finishes.
    Typically, we don’t use wait() directly for thread completion — instead, we
 use join().

 The wait() method is defined in the Object class, not in Thread. That’s because
 in Java every object has a monitor lock (the thing used for synchronization).
 wait() tells the current thread to pause and release the lock of that object,
 until another thread calls notify() or notifyAll() on the same object.
 Since all objects in Java can be used as monitors, the wait(), notify(), and
 notifyAll() methods are part of the Object class.
 */