package constructor2;

public class Drive {
    public static void main(String[] args) {
        Car swift = new Car();{
            swift.drive();
            swift.drive();
            swift.drive();
            swift.drive();

            swift.addFuel(3);
            swift.getCurrentFuelInLiter();
        }
    }
}
