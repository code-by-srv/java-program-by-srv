import java.util.Scanner;

public class Summation {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the First Number");
		
		int a = sc.nextInt();
		System.out.println("Enter your Second Number");
		
		int b = sc.nextInt();
		int c = a+b;
	
		
		System.out.println(" Your Summation is " + c);
	}
}