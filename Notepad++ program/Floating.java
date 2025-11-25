//wap to multiply two floating point numbers.

import java.util.Scanner;

public class Floating {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the value of  a ");
		float a = input.nextFloat();
		
		System.out.println("Enter the value of b ");
		float b = input.nextFloat();
		
		float c = a*b;
		System.out.println("Product of a and b is " + c );
		
	}
}

