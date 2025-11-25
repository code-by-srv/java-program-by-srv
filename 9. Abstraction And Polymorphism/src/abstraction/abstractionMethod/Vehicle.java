package abstraction.abstractionMethod;

public abstract class Vehicle {

    public abstract void start();

    public void engineSound(){
        System.out.println("Vroom Vroom Vroom");
    }

}

/*
We have declared a abstract class(i.e. Vehicle) and in this abstract class we have
declared a abstract method(i.e. chabhi) and a normal method (i.e. start). you have
to first define or implement the abstract method in child class then you can access
 both type of methods through creating object of child class.
 */