// wap to perform a bitwiseXOR operation on two numbers.

import java.util.Scanner;

public class bitwiseXOR {
	
public static void main(String[] args) {
	
	Scanner input = new Scanner(System.in);
	
	System.out.println("Enter your First Number");
	int num1 = input.nextInt();
	
	System.out.println("Enter your Second Number");
	int num2 = input.nextInt();
	
	int bitwise = num1 ^ num2;
	
	System.out.println("Result after BitwiseXOR operation is : " + bitwise);
}
}
