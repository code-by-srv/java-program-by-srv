import java.util.Scanner;

class Gcd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number ");
        int first = input.nextInt();
        System.out.println("Enter second number");
        int second = input.nextInt();
        int gcd = isgcd(first,second);
        System.out.println("GCD is:" + gcd);
    }
    public static int isgcd(int num1,int num2) {
        int gcd = 1;
        int least = isleast(num1, num2);
        int i = 2;
        while (i<=least) {
            if(num1 % i ==0 && num2 % i ==0) {
                gcd = i;
            }
            i++;

        }
        return gcd;

    }
    public static int isleast(int a,int b) {
        if(a>b) {
            return a;
        }
        else {
            return b;
        }
    }

}
