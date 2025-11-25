 class Twodimensionarray {
     public static void main(String[] args) {
         int[][] arr = {{8,4,5},{1,2,},{11,12,13}};

         int i = 0;
         while(i<arr.length){
             int j = 0;
             while (j<arr[i].length){
                 System.out.print(arr[i][j] + " ");
                 j++;
             }
             System.out.println();
             i++;

         }


     }
}
