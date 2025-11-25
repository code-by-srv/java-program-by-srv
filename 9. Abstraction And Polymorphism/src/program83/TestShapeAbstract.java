package program83;

public class TestShapeAbstract {
    public static void main(String[] args) {

        Circle cir = new Circle(5);
        System.out.printf("Area of Circle is: %f\n",cir.calculateArea());

        Square sq = new Square(5.5);
        System.out.printf("Area of square is: %f",sq.calculateArea());
    }
}
