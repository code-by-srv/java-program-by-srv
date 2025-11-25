 class  Car {

    int noOfWheels;
    int noOfDoors;
    int maxSpeed;
    String colour;
    String modelName;


    public Car(String modelName, String colour, int maxSpeed, int noOfDoors, int noOfWheels) {
        this.modelName = modelName;
        this.colour = colour;
        this.maxSpeed = maxSpeed;
        this.noOfDoors = noOfDoors;
        this.noOfWheels = noOfWheels;


    }

    @Override
    public String toString() {
        return "Car{" +
                "noOfWheels=" + noOfWheels +
                ", noOfDoors=" + noOfDoors +
                ", maxSpeed=" + maxSpeed +
                ", colour='" + colour + '\'' +
                ", modelName='" + modelName + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Car nexon = new Car("Ev","black",120,4,4);
        System.out.println(nexon);
    }
}
