import java.util.Scanner;

class DeleteElementInArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         int[] myArr = ArrayUtility.inputArray();
         System.out.println("Enter the number you want to delete");
         int num = input.nextInt();
         int[] finalArray = deleteNumber(myArr,num);
         System.out.println("New array is ");
         int i = 0;
         while (i< finalArray.length){
             System.out.println(finalArray[i]);
             i++;
         }


     }
     /* First check the occurences of the number you want to delete then delete the element along with
     its occurence  if any, to make new array and return the new array to main method.
     (i) calculate new size of the array(newArr) by removing occurences(int newSize = arr.length - occ )
     (ii) now run two iteration i & j simultaneosly, i for old array and j for new array
     (iii) put condition as, if array of the old element is not equal to the number you want to delete
           then only copy the ith element of old array into the jth element of new array & return the new array.
      */
     public static int[] deleteNumber(int[] arr, int num){
         int occ = 0;
         int index = 0;
         while (index< arr.length) {
             if (arr[index] == num) {
                 occ++;
             }
             index++;
         }
         if (occ==0){
             return arr;
         }
         int newSize = arr.length - occ;
         int[] newArr = new int[newSize];

         int i = 0, j=0;
         while (i< arr.length){
             if (arr[i] != num){
                 newArr[j] = arr[i];
                 j++;
             }
             i++;
         }

         return newArr;




     }

}
