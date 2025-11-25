package Object.class1;

public class Car {
    int noOfWheel;
    float currentFuelInLiters;
    String colour;
    float maxSpeed;
    int noOfSeat;

    public void drive(){
        System.out.println("Car is driving");
        currentFuelInLiters--;
    }
    public void addFuel(float fuel){
        currentFuelInLiters += fuel;
    }
    public float getCurrentFuelInLiters(){
        return currentFuelInLiters;
    }

}
