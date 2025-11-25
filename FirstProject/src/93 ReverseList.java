import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class ReverseList {
     public static void main(String[] args) {
         List<Integer> intList = Arrays.asList(2,5,7,9,12,22);
         System.out.println(intList);

         reverse(intList);
         System.out.println(intList);
     }
     public static void reverse(List<Integer> list){
         Collections.reverse(list);
     }
}
