import java.util.Scanner;

class SumAndAvgOf2DArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the size of the rows");
         int rows = input.nextInt();
         System.out.println("Enter the size of the column");
         int columns = input.nextInt();

         int[][] myArr = new int[rows][columns];
         int i = 0;
         while (i<myArr.length){
             int j =0;
             while (j<myArr[i].length){
                 System.out.println("Enter the element of row "+(i+1)+" column "+(j+1));
                 myArr[i][j] = input.nextInt();
                 j++;
             }
             i++;
         }
         int summation = calculatesum(myArr);
         System.out.println("Sum of the element of arry is: "+summation);
         float average = calculateavg(myArr);
         System.out.println("Average of the element is: "+average);

     }
     public static int calculatesum(int[][] arr){
         int sum =0;
         int i =0;
         while (i< arr.length){
             int j = 0;
             while (j<arr[i].length){
                 sum = sum + arr[i][j];
                 j++;
             }
             i++;
         }
         return sum;
     }
     public static float calculateavg(int[][] arr){
         if (arr.length==0){
             return 0;
         }
         int row = arr.length;
         int col = arr[0].length;
         float size = row*col;
         return calculatesum(arr)/size;
     }

}
