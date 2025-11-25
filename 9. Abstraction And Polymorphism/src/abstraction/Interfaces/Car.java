package abstraction.Interfaces;

public class Car implements Transport,Vehicle {


    @Override
    public void start() {
        System.out.println("Engine is Starting");
    }

    @Override
    public void engineSound() {
        System.out.println("Vroom Vroom Vroom");
    }
}
