package polymorphism.Casting.UpCasting;

public class TestUpCasting {
    public static void main(String[] args) {

        Vehicle v = new Vehicle();
        Vehicle c = new Car(); //Child class rah sakta hai parent ke reference pe

        castTest(v);
        castTest(c);
    }
    public static void castTest(Vehicle v){
    }
}
/*
 Upcasting converts subclass reference to superclass reference.
 Parent ke reference(address) pe child rah sakta hai.
 Parent class ke reference pe child class ka reference rah sakta hai.
 */
/*
 We have declared a static method called castTest, and we have passed Vehicle class
 as an argument in this method. Now if we call this static method in main method
 then it will take reference of  vehicle class, and we know that vehicle class has
 the reference of child class so it will take both vehicle and class reference as
 an argument.
 */