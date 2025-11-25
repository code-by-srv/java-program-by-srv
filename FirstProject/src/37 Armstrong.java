import java.util.Scanner;
 class Armstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int first = input.nextInt();
        boolean number = isArmstrong(first);

    }
    public static boolean isArmstrong(int num) {
        while (num>0) {
            int digit = num%10;
            num = num/10;

        }
        return false;
    }
    public static int pow(int num1, int num2) {
        int result = 1;
        int i = 0;
        while (i<num2) {
            result = result*num1;
            i++;
        }
        return result;
    }
    public static int noofDigit(int num) {
        int digit = 0;
        while (num>0) {
            digit++;
            num = num/10;
        }
        return digit;
    }
}
