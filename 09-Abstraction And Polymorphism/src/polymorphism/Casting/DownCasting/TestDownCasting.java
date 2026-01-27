package polymorphism.Casting.DownCasting;

public class TestDownCasting {
    public static void main(String[] args) {

        Vehicle veh = new Vehicle();
        Car car = new Car();

        //Car cVeh = new Vehicle();  child ke reference pe parent nahi rah sakte hain.
    }
}

/*
Down casting converts superclass reference to sub class reference.
Child ke address(reference) pe parent nahi reh sakte hain.
It is automatically not allowed but using explicit casting it can be done manually.
 */