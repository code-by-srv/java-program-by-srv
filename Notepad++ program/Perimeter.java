//wap to calculate perimeter of a rectangle.

import java.util.Scanner;

public class Perimeter {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the value of length ");
		int l = input.nextInt();

		System.out.println("Enter the value of Width ");
		int b = input.nextInt();
		
		int c = 2*l+2*b;
		
		System.out.println("Perimeter of the Rectangle is " + c);
	}
}

