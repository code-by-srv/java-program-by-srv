 class PalindromeArray {
     public static void main(String[] args) {
         int [] myArr = ArrayUtility.inputArray();
         boolean palindrome = isPalindrome(myArr);
         if (palindrome){
             System.out.println("Array is palindrome");
         }
         else {
             System.out.println("Array is not palindrome");
         }

     }
     public static boolean isPalindrome(int[] arr){
         int i =0;
         while (i< arr.length/2){
             if (arr[i] != arr[(arr.length-1)-i]){
                 return false;
             }
             i++;
         }
         return true;
     }
}
