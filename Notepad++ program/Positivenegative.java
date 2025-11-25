// wap to determine the number is positive, Negative or Zero.

import java.util.Scanner;

public class Positivenegative {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter a Number");
		int num = input.nextInt();
		
		if(num > 0) {
			System.out.println(num + " : is Positive");
		}
		else if(num < 0){
			System.out.println(num + " : is Negative");
		}
		else {
			System.out.println("Your number is Zero");
		}
	}
}