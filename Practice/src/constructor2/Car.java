package constructor2;

public class Car {
    int noOfWheel;
    String colour;
    float fuelInLiter;
    int maxSpeed;

    public void drive(){
        System.out.println("Car is starting");
        System.out.println("Initial fuel is "+fuelInLiter);
        fuelInLiter--;

    }
    public void addFuel(int fuel){
        fuelInLiter += fuel;
    }
    public void getCurrentFuelInLiter(){
        if (fuelInLiter<1){
            System.out.println("Your vehicle is in reserve mode kindly refuel");
        }else {
            System.out.println("Keep driving ! ");
        }
    }
}
