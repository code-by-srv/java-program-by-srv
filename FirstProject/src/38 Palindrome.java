import java.util.Scanner;

class palindrome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number");
        int number = input.nextInt();

        int num = palindrome(number);
        if(number==num) {
            System.out.println("This is a palindrome number");
        }
        else {
            System.out.println("This is not a palindrome number");
        }
    }
    public static int palindrome(int num) {

        int sum = 0;
        while (num>0) {
            int rem = num % 10;
            sum = sum*10 + rem;
            num = num/10;
        }
        return sum;



    }
}
