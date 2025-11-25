import java.util.Scanner;

class Lcm {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number");
        int num1 = input.nextInt();
        System.out.println("Enter second number");
        int num2 = input.nextInt();
        int lcm = isLcm(num1,num2);
        System.out.println("LCM is :" + lcm);
    }
    public static int isLcm(int first, int second) {
        int i = 1;
        while (i<=second) {
            int mult = first*i;
            if (mult % second==0) {
                return mult;
            }
            i++;
        }
        return 0;

    }

}
