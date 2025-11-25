// wap to execute condition with in the condition.

import java.util.Scanner;

public class Condition {
	

public static void main(String[] args) {
	
	Scanner input = new Scanner(System.in);
	
	System.out.println("Are you a Male? Enter true or false");
	boolean name = input.nextBoolean();
	
	System.out.println("Enter your Age");
	int age = input.nextInt();
	
	if(name) {
		System.out.println("Your are male ");
		if(age>60) {
			System.out.println(" and you will get 60% discount.");
		}
		else {
			System.out.println(" and you will get 30% discount.");
		}
		
	}
	else {
		System.out.println(" You are a Female");
		if(age>60) {
			System.out.println(" and you will get 75% discount.");
		}
		else {
			System.out.println(" and you will get 50% discount.");
		}
	}
}

}