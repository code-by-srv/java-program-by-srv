import java.util.Scanner;

 class Summationwhile {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value till you want summation");
          int num = input.nextInt();
          int sum = 0;
          int i = 1;

        while(i<=num) {
            sum = sum + i;
            i++;

        }
        System.out.println("the summation is : " + sum);

    }
}
