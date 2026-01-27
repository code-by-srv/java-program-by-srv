class ReverseArray {
     public static void main(String[] args) {
         int[] myArr = ArrayUtility.inputArray();
         System.out.println("Array after reversing the element is");
         int[] finalArray = reverse(myArr);
         int i =0;
         while (i< finalArray.length){
             System.out.println(finalArray[i]);
             i++;
         }
     }

     public static int[] reverse(int[] arr){
         int i = 0;
         while (i<arr.length/2) {
             int swap = arr[i];
             arr[i] = arr[(arr.length-1)-i];
             arr[(arr.length-1)-i] = swap;
             i++;
         }
         return arr;
     }

}
