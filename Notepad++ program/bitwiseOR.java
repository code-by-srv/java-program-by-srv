// wap to perform bitwiseOR operation on two numbers.

import java.util.Scanner;

public class bitwiseOR {
	
	public static void main(String[] args) {
	
	Scanner input = new Scanner(System.in);
	
	System.out.println("Enter your First Number");
	int num1 = input.nextInt();
	
	System.out.println("Enter your Second Number");
	int num2 = input.nextInt();
	
	int bitwise = num1 | num2;
	
	System.out.println("Result of bitwiseOR operation of two number is: " + bitwise);
	
	}
	
}