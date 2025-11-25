import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Comparator {
     public static void main(String[] args) {
         List<String> list = Arrays.asList("Lion","Tiger","Deer");
         System.out.println(list);

         sortInDescending(list);
         System.out.println(list);

     }
     public static void sortInDescending(List<String> stringList){
         Collections.sort(stringList);
     }
}
