package Object.class2;

import Object.class1.Car;

public class Drive {
    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
        car.addFuel(5);
        car.getCurrentFuelInLiters();
    }
}
