//wap to show a given number is odd or even using bitwise operation.

import java.util.Scanner;

public class Bitwiseoddeven {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter you number");
		int num = input.nextInt();
		
		int bitwise = num & 1;  //binary representation of 1 and any odd number have 1 in the unit place. after applying AND(&) operation (b/w Odd No. and 1) result will always produce 1 in unit place which is true for a odd number.
		if(bitwise == 1) {
			System.out.println("this is a odd number");
			
		}
		else {
			System.out.println("this is a even number");
		}
	}
	
}