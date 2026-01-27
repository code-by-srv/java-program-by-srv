 class RightDownwardPyramid {
     public static void main(String[] args) {

         int row =5;

         for (int i=0; i<5; i++){
             for (int j=0; j<i; j++){
                 System.out.print("   ");
             }
             for (int k=0; k<row-i;k++){
                 System.out.print(" * ");
             }
             System.out.println();
         }

     }


}
