// wap to show the Right shift operation.

import java.util.Scanner;

public class Rightshift {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your Number");
		int num = input.nextInt();
		
		int bitwise = 4 >> 1;
		
		System.out.println("Result after Right shift operation is : " + bitwise);
		
	}
}