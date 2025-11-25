// wap to calculate area of the circle.

import java.util.Scanner;

public class Circlearea1 {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the value of Radius in cm");
		float r = input.nextFloat();
		
		float pi =3.14f;
		
		float area = pi*r*r;
		
		System.out.println("Area of the circle is " + area + "cm2");
		
		
		
		
	}
}