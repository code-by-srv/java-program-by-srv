// wap to calculate compound interest.

import java.util.Scanner;


public class Compoundinterest {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the value of the Principle ");
		double p = input.nextDouble();
		
		System.out.println("Enter the value of the Rate");
		double r = input.nextDouble();
		
		System.out.println("Enter the value of the Time in Years");
		double t = input.nextDouble();
		
		double ci = p*Math.pow((1+r/100), t);
		
		System.out.println("Value of the Compound Interest is " + ci);
	}
}