/* Two classes can use each other properties or methods
 by creating the object of that class, whose properties or methods
 we want to use. */
    class Car {

    /* we are defining the properties(instance variables) of the class(i.e. Car)
     ye sab 'car' name ke "class" ke 'properties' hain.*/
     int noOfWheel;
     String colour;
     float maxSpeed;
     float currentFuelInLiters;
     int noOfSeats;


     /* Now we are defining the instance methods of the class(i.e. Car)
      Ye sab 'car' name ke "class" ke 'methods' hain. */

    public Car start() {
        if(currentFuelInLiters==0) {
            System.out.println("You have no fuel to drive");
        }
        else if (currentFuelInLiters<5) {
            System.out.println("You are in reserve mode");
            currentFuelInLiters--;
        }
        else{
            System.out.println("Your car is started");
        }
        return this;
    }
    public void drive() {
        currentFuelInLiters--;
            System.out.println("Car is driving");


    }
    public void addFuel(float fuel) {
        currentFuelInLiters += fuel;
    }

    public float getCurrentFuelevel() {
        return currentFuelInLiters;
    }

    /*Now we have created a class(i.e. Car), but to use this class by creating the
    objects of this class in main method */


}

