package polymorphism.SuperKeyword;

public class Car extends Vehicle{
     String brand = "Car brand";  // child instance variable

    Car(){    //child class constructor
        super();  //Calling parent constructor
        System.out.println("Car constructor called"); //message of child constructor
    }

    void showDisplay(){
        System.out.println("Car brand: "+brand); //Calling own instance variable
        System.out.println("Vehicle brand: "+super.brand); //Calling parent instance variable

        super.display(); //Calling parent's method
    }


}
