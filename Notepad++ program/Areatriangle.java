//wap to calculate area of triangle.

import java.util.Scanner;

public class Areatriangle {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the value of base ");
		float base = input.nextFloat();
		
		System.out.println("Enter the value of height");
		float height = input.nextFloat();
		
		float area = 0.5f*base*height;
		
		System.out.print("Area of the Triangle is " + area);
	}
}