import java.util.Scanner;

 class Summationwhileodd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the limit till you wnant to calculate summation");
        int limit = input.nextInt();
        int sum = 0;
        int a = 1;
        while (a<=limit) {
            sum = sum + a;
            a = a+2;
        }
        System.out.println("sum of the odd series is :" + sum);

    }
}
