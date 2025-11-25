//wap to check even or odd number.

import java.util.Scanner;

public class Evenodd {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter the value a");
		int a = input.nextInt();
		
		if(a%2==0) {                       //Put no semi-colon after condition bracket.
			
			System.out.println(a + " is Even");
		}
		
		else {
			
			System.out.println(a+ " is Odd");
		}
		
		
	}
}