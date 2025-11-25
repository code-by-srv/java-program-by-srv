import java.util.Scanner;

 class Oddsumpractice1 {
    public static void main(String[] args) {

        int num = isOddSum();
        System.out.println("sum of odd number is: " + num);
    }
    public static int isOddSum() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = input.nextInt();

        int i=1;
        int sum = 0;
        while (i<=num) {
            sum = sum+ i;
            i=i+2;
        }
        return sum;


    }
}
