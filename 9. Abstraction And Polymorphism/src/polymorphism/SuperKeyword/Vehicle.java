package polymorphism.SuperKeyword;

public abstract class Vehicle {
     String brand = "Generic Vehicle";

    Vehicle(){
        System.out.println("Vehicle constructor called"); //message of parent constructor
    }

    void display(){
        System.out.println("this is a vehicle");
    }

}

/*
 super keyword is used to access immediate parent class instance variables,
 constructors and methods.
 */