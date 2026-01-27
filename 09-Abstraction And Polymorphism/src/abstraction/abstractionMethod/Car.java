package abstraction.abstractionMethod;

public  class Car extends Vehicle{
    @Override
    public void start() {
        System.out.println("Engine is starting");
    }
}

/*
It is the responsibility of the child class to implement the abstract method of the
parent class, but it is optional for the child class to implement the abstract
method. child class can pass on this responsibility to another child class by making
itself an abstract class.
 */