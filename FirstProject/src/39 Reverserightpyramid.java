import java.util.Scanner;

class Reverserightpyramid {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();

        while (a>0) {
            System.out.print("*");
            int row = 1;
            while(row<a) {
                System.out.print("*");
                row++;
            }
            a--;
            System.out.println();
        }
    }
}
