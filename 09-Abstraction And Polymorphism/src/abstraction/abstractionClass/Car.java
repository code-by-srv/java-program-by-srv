package abstraction.abstractionClass;

public class Car extends Vehicle{
    public void engineSound(){
        System.out.println("Vroom Vroom Vroom");
    }
}

/*
As parent abstract class has no abstract method so we don't have to implement
abstract method in the subclass or child class.
 */