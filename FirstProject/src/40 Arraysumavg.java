 class Arraysumavg {
     public static void main(String[] args) {
         int[] myarr = {1, 3, 5, 7, 9};
         int summation = isSum(myarr);
         System.out.println("Summation of the element of the array is : " + summation);
         int average = isAvg(myarr);
         System.out.println("Average of all the elements of the array is : " + average);

     }
         public static int isSum(int[] myarr) {

             int sum = 0;
             int index = 0;
             while (index < myarr.length) {
                 sum = sum + myarr[index];
                 index++;

             }
             return sum;
         }
         public  static int isAvg(int[] myarr) {
             int sum = 0;
             int index = 0;
             while (index < myarr.length) {
                 sum = sum + myarr[index];
                 index++;
             }
             int avg = sum / (myarr.length);
             return avg;

         }
}
