import java.util.Scanner;

 class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number up to which you want factorial");
        int num = input.nextInt();
        long fact = factorial(num);
        System.out.println("Factoril is: " + fact);

    }

    public static long factorial(int val) {

        if (val < 2) {
            return 1;
        }

        int i = 2;
        long fact = 1;
        while (i <= val) {

            fact = fact * i;
            i++;

        }
        return fact;

    }
}