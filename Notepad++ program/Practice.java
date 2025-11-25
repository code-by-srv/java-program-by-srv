// wap to print * in reverse order.

public class Practice {
	
	public static void main(String[] args) {
		
		int a = 1;
		while(a<=5) {
			System.out.print("*");
			int row = 1;
			while(row<a) {
				System.out.print("*");
				row++;
			}
			a++;
			System.out.println();
		}
	}
}
