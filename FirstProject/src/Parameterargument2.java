/* Calling the method by declaring the parameter in new method, also assigning or giving the value to the
"Argument" in main method. */

public class Parameterargument2 {
    public static void main(String[] args) {
       int num = summation(4,7);
        System.out.println("Summation is : " + num);
    }
    public static int summation(int first, int second) {
        int sum = (first + second);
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