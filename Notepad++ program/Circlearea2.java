// wap to calculate area of the circle.

import java.util.Scanner;

public class Circlearea2 {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the value of radius");
		double r = input.nextDouble();
		
		double area = Math.PI*r*r;
		
		System.out.println("Area of the circle is " + area);
	}
}