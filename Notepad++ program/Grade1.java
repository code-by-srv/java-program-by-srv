// wap to // wap to calculate grade based on %marks.


import java.util.Scanner;

public class Grade1 {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your marks in Percentage");
		int grade = input.nextInt();
		
		if(grade>=90) {
			System.out.println("Your Grade is : A");
		}
		else if(grade>=75) {
			System.out.println("Your Grade is : B");
		}
		else if(grade>=60) {
			System.out.println("Your Grade is : C");
		}
		else if(grade>=30) {
			System.out.println("Your Grade is : D");
		}
		else {
			System.out.println("Your Grade is : F");
		}
	}
}