import java.util.Scanner;

class Search2DArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the size of the rows");
         int rows = input.nextInt();
         System.out.println("Enter the size of the columns");
         int columns = input.nextInt();
         int[][] myArr = new int[rows][columns];
         int i=0;
         while (i<rows){
             int j = 0;
             while (j<columns){
                 System.out.println("Enter element of row No. " +(i+1)+
                         " column No. " +(j+1));
                 myArr[i][j] = input.nextByte();
                 j++;
             }
             i++;
         }
         System.out.println("Enter the number you want to search in the array");
         int num = input.nextInt();

         boolean isFound = searchArray(myArr,num);
         if (isFound){
             System.out.println("Your number was found");
         }
         else {
             System.out.println("Your number was not found");
         }


     }
     public static boolean searchArray(int[][] arr, int num){
         int i = 0;
         while (i< arr.length){
             int j = 0;
             while (j<arr[i].length){
                 if (arr[i][j] == num){
                     return true;
                 }
                 j++;
             }
             i++;
         }
         return false;

     }
}
