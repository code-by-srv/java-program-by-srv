import java.util.Scanner;

class Arraysearching {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the number you want to search in array");
         int num = input.nextInt();
         int[] newarr = {12,23,34,45,56,67,78,89};  //declaration and initialization of array at same time.
         boolean result = isFound(newarr,num);
         if(result) {
             System.out.println("Number you have searched is found in array");
         }
         else {
             System.out.println("your number is not found in array");
         }

     }
     public static boolean isFound(int[] newarr,int num) {

         int index = 0;
         while (index < newarr.length) {
             if(newarr[index]==num) {
                 return true;
             }
             index++;

         }
         return false;

     }
}
