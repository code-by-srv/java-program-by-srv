//wap to swap two numbers using a third variable.

import java.util.Scanner;

public class Swap {

   public static void main(String[] args) {
   
   Scanner sc = new Scanner(System.in);
   
   System.out.println("Enter the Value of a ");
   
   int a = sc.nextInt();
   
   System.out.println("Enter value of b ");
   
   int b = sc.nextInt();
   System.out.println("Value of a before swapping " + a);
   System.out.println("Value of b before swapping " + b);
   
   int c = a;
   a = b;
   b = c;
   
   System.out.println("value of a after swapping " + a );
   System.out.println("value of b after swapping " + b );
   
   
   
  
   }
}