package polymorphism.Casting.ExplicitCasting;

public class TestExplicitCasting {
    public static void main(String[] args) {

        Vehicle veh = new Vehicle();
        Car car = new Car();

        Car cveh = (Car) new Vehicle();  //This is explicit casting of parent in child

    }
}
/*
As down casting is automatically  not allowed but using explicit casting it is done
manually.
 */

