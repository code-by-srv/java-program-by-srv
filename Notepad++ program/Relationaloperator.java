// wap to check eligibility of driving license.

import java.util.Scanner;

public class Relationaloperator {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter Your Age");
		int age = input.nextInt();
		
		if(age < 18 || age > 70) {
			
			System.out.println("You are Not Eligible");
		}
		
		else {
			System.out.println("You are eligible for driving license");
		}
	}
}