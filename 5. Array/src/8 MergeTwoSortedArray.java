 class MergeTwoSortedArray {
     public static void main(String[] args) {
         int[] myArr1 = ArrayUtility.inputArray();
         int[] myArr2 = ArrayUtility.inputArray();
         int[] finalMerge = merge(myArr1, myArr2);
         System.out.println("Final Array after merging two sorted array");
         int i = 0;
         while (i< finalMerge.length){
             System.out.println(finalMerge[i]);
             i++;
         }
     }

      /* loop will run till end of array length of both array, then we are checking whichever element is smaller
      we will put that element in merged array till one of the loop ends and then we will assign remaining
       element of ongoing loop in merged array*/

     public static int[] merge(int[] arr1, int[] arr2){
         int newSize = arr1.length + arr2.length;
         int[] mergeArr = new int[newSize];

         int i=0, j=0, k=0;
         while (i< arr1.length || j< arr2.length){
             if (j== arr2.length  ||  i< arr1.length && arr1[i] < arr2[j]){
                 mergeArr[k] = arr1[i];
                 i++;
                 k++;
             }
             else {
                 mergeArr[k] = arr2[j];
                 j++;
                 k++;

             }
         }
         return mergeArr;
     }
}
