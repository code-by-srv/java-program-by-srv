package constructor;

public class Drive {
    public static void main(String[] args) {
        Car swift = new Car(50000, "Blue");
        System.out.println(swift.price);
        System.out.println(swift.colour);
    }
}
