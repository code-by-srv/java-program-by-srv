import java.util.Scanner;

class sortedArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the size of the array size");
         int size = input.nextInt();
         int[] myArr = new int[size];
         int index = 0;
         while (index<size) {
             System.out.print("Enter the element number "+(index+1)+" : ");
             myArr[index] = input.nextInt();
             index++;
         }
         boolean inc = isIncreasing(myArr);
         boolean dec = isDecreasing(myArr);
         if (inc  ||  dec){
             System.out.println("Your array is sorted");
         }
         else {
             System.out.println("Your array is not sorted");
         }

     }
     public static boolean isIncreasing(int[] myArr) {
         int index=0;
         while (index< myArr.length-1) {  // loop until index < myArr.length - 1, so that myArr[index + 1] is always valid.

             if(myArr[index] >= myArr[index+1]) {
                 return false;
             }
             index++;
         }
         return true;

     }
     public static boolean isDecreasing(int[] myArr) {
         int index = 0;
         while (index<myArr.length-1){     //loop until index < myArr.length - 1, so that myArr[index + 1] is always valid.


             if(myArr[index] <= myArr[index+1]) {
                 return false;
             }
             index++;
         }
         return true;
     }
}
