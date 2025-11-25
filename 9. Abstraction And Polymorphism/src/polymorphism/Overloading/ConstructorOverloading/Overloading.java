package polymorphism.Overloading.ConstructorOverloading;

public class Overloading {

    Overloading(){
        System.out.println("Constructor is calling you");
    }
    Overloading(String pop){
        System.out.println(pop);

    }

    public static void main(String[] args) {
        Overloading over = new Overloading();
        Overloading ov = new Overloading("mop");
    }
}
/*
 We know that the Constructor name will be same as the class name but in this case
 both constructors have same name but they are taking different argument(the first
 constructor is not taking any argument but second constructor is taking string as
 its argument). This is called constructor overloading.
 */