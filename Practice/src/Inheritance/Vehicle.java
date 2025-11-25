package Inheritance;

public class Vehicle {
    public int noOfWheels;
    public String colour;
    public int tankInLitre;

    public Vehicle(int noOfWheels, String colour, int tankInLitre) {
        this.noOfWheels = noOfWheels;
        this.colour = colour;
        this.tankInLitre = tankInLitre;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Vehicle{");
        sb.append("noOfWheels=").append(noOfWheels);
        sb.append(", colour='").append(colour).append('\'');
        sb.append(", tankInLitre=").append(tankInLitre);
        sb.append('}');
        return sb.toString();
    }


}
