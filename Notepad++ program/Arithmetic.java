//wap that takes two numbers and perform all arithmetic operation.

import java.util.Scanner;

public class Arithmetic {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value of a ");
		int a = sc.nextInt();
		
		System.out.println("Enter the value of b ");
		int b = sc.nextInt();
		
		System.out.println("Summation of a and b is " + (a+b));
		System.out.println("Substraction of a and b is " + (a-b));
		System.out.println("Multiplication of a and b is " + (a*b));
		System.out.println("Division of a and b is " + (a/b));
		System.out.println("Remainder of a and b is " + (a%b));
	}
}