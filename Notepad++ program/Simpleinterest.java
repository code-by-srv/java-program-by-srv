//wap to calculate Simple Interest.

import java.util.Scanner;

public class Simpleinterest {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the value of Principle");
		double p = input.nextDouble();
		
		System.out.println("Enter the value of Rate");
		double r = input.nextDouble();
		
		System.out.println("Enter the value of Time in years");
		double t = input.nextDouble();
		
		double si = (p*r*t)/100;
		
		System.out.println("Value of the Simple Interest is " + si);
	}
}