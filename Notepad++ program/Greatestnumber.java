// wap to determine greatest number among three given number.

import java.util.Scanner;

public class Greatestnumber {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter First Number");
		int a = input.nextInt();
		
		System.out.println("Enter Second Number");
		int b = input.nextInt();
		
		System.out.println("Enter Third Number");
		int c = input.nextInt();
		
		if(a>b && a>c){
			System.out.println(a + " : is the Greatest Number");
		}
		else if(b>a && b>c) {
			System.out.println(b + " : is the Greatest Number");
		}
		else {
			System.out.println(c + " : is the Greatest Number");
		}
	}
}