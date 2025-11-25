package Program81;

public class EqualsAndHashCodeTest {
    public static void main(String[] args) {

        Person person1 = new Person("Ramesh",30,"xyz");
        Person person2 = new Person("Ramesh",30,"xyz");

        if (person1.equals(person2)){
            System.out.println("equals");
        }
        else {
            System.out.println("Not equals");
        }
    }
}
