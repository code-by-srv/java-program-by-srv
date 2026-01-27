package polymorphism.MethodOverriding;

public class TestOverriding {
    public static void main(String[] args) {
        Vehicle veh = new Vehicle();
       // veh.start();

        Car car = new Car();
        car.start();  // Override method message will print

    }
}
