import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Frequency {
     public static void main(String[] args) {
         List<Integer> intList = Arrays.asList(3,4,7,3,6,3,5,3);

         System.out.println(Collections.frequency(intList,3));

     }

}
