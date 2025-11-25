// wap to show the use of left shift operator.

import java.util.Scanner;

public class Leftshift {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your Number");
		int num = input.nextInt();
		
		int bitwise = num << 1;
		
		System.out.println("Result after Bitwise operation is : " + bitwise);
	}
}