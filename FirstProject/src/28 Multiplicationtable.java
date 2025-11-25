import java.util.Scanner;

class Multiplicationtable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = input.nextInt();
        isMultiplicationtable(num);
    }
    public static void isMultiplicationtable(int num1) {
        int i = 1;
        while (i <= 10) {
            System.out.println(num1 + " x" + i + " =" + num1 * i);
            i++;
        }
        System.out.println();

    }





}