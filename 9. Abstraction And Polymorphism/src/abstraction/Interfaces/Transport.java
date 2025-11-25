package abstraction.Interfaces;

public interface Transport {
    public abstract void start();    // Only abstract method can be declared in an interface.

}

/* it's optional to write public & abstract while declaring abstract method in the
    interface because we only declare abstract method in an interface and this
    method is public in nature so that it can be inherited in a class.
 */