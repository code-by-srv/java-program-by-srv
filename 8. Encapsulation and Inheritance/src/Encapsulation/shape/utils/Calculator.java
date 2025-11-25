package Encapsulation.shape.utils;

import Encapsulation.shape.geometry.Circle;
import Encapsulation.shape.geometry.Rectangle;

public class Calculator {
    public static void main(String[] args) {
        Circle cir = new Circle(7.3);
        Rectangle rec = new Rectangle(12,8);

        double cirArea = Math.PI* Math.pow(cir.radius,2);
        long recArea = rec.length*rec.width;

        System.out.printf("Area of ciecle: %f, Area of rectangle is: %d",cirArea,recArea);



    }
}
