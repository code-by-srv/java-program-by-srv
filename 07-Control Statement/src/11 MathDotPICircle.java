import java.util.Scanner;

class Circle {
    double radius;

    Circle(double radius){
        this.radius=radius;
    }

    double getCircumference(){
        return 2*Math.PI*radius;
    }

    double getArea(){
        return Math.PI*Math.pow(radius,2);
    }

    @Override
    public String toString() {
        return "Circle Props:radius in mm:" + radius
                + ",circumference in mm:" + getCircumference()
                + ",area in mm2:" + getArea() ;
    }

    public static void main(String[] args) {
        System.out.println("Enter the radius");
        Scanner input = new Scanner(System.in);
        long radius = input.nextLong();
        Circle circle = new Circle(radius);
        System.out.println(circle.toString());

     }
}
