// wap to determine age category.

import java.util.Scanner;

public class Agecategory {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter Your Age");
		int age = input.nextInt();
		
		if(age<13) {
			System.out.println("You are a Child");
		}
		else if(age>=13 && age<20) {
			System.out.println("You are a Teen");
		
		}
		else if(age>=20 && age<60) {
			System.out.println("You are an Adult");
		}
		else {
			System.out.println("You are a Senior Citizen");
		}
	
	}
}
