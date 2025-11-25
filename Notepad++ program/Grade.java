// wap to calculate grade based on %marks.

import java.util.Scanner;

public class Grade {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter Your Grade Percentage");
		int grade = input.nextInt();
		
		if(grade>=90) {
			System.out.println("You have secured A grade");
		}
		else if(grade<90 && grade>=75) {
			System.out.println("You have secured B grade");
		}
		else if(grade<75 && grade>=60) {
			System.out.println("You have secured C grade");
		}
		else if(grade<60 && grade>=30) {
			System.out.println("You have secured D grade");
		}
		else {
			System.out.println("You have secured F grade");
		}
		
		
	}
}