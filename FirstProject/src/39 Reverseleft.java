import java.util.Scanner;

 class Reverseleft {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        reverseLeft(num);
    }
    public static void reverseLeft(int row){
        int j = 0;
        while (row>0) {
            while (j<row-1){
            System.out.print("* ");
                j++;
            }
            System.out.println();


        }

//            int i = 0;
//            int maxrow = row;
//            while(i<= maxrow-row) {
//                System.out.print("* ");
//            }
//            System.out.println();
//              row--;












    }

}
