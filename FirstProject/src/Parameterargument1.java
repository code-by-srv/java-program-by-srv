/* calling the method without declaring the parameters in new method and without
 assigning or giving value to the "Argument" in main method.*/

import java.util.Scanner;

 class Parameterargument1 {
    public static void main(String[] args) {

        int num = sumTwoNumber();
        System.out.println("sum is:" + num );

    }
public static int sumTwoNumber()  {
        Scanner input = new Scanner(System.in);
    System.out.println("Enter the first Number");
        int first = input.nextInt();
    System.out.println("Enter the second Number");
        int second = input.nextInt();
        int sum = first + second;
        return sum;
}
}
/*
"sum" variable is redundant here so you can directly write  "int sum = first + second "
as : return (first +second);
 */

/* There is no need to introduce a new integer "num" to call the method in main method, you can directly
call the method in println, as println itself is a method and you can recall the method as its argument
in main method. like: system.out.println("the sum is: "+ summation() )
 */