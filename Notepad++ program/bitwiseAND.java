// wap to shows bitwiseAND of two numbers

import java.util.Scanner;

public class bitwiseAND {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the First Number");
		int num1 = input.nextInt();
		
		System.out.println("Enter the Second Number");
		int num2 = input.nextInt();
		
		int bitwise = num1 & num2;
		
		System.out.println("Result of Bitwise operation of the two Number is " + bitwise);
	}
}
