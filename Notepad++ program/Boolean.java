// wap to to execute if-else conditionality by taking input in Boolean;


import java.util.Scanner;

public class Boolean {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter true or false");
		boolean name = input.nextBoolean(); 
		
		if(name) {
			System.out.println("AB loves Rekha");
		}
		else {
			System.out.println("Rekha loves AB");
		}
	}
}