package polymorphism.MethodOverriding;

public class Car extends Vehicle{

    public void start(){   // method overriding
        System.out.println("Engine is starting");

    }
}

/*
 If you name your method in child class, same as method name in parent class
 then this is called overriding of method. Now message of parent class method
 will be replaced or override with child class method having same name.

 Her we are calling a parent start() method using super keyword, although it is
 not needed in this case.
 */