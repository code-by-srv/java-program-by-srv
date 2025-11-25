import java.awt.*;
import java.util.List;

class StringFilterAndConcatenate {
     public static void main(String[] args) {
         List<String> strList = List.of("RammanoharLohiya","AtalBihariBajpayee",
                                        "Ram","Shyam","Ghanshyam");
         String result = strList.stream()
                                .filter(list -> list.length() > 10)
                 .reduce(" ",(a, b) -> a + " " +b);
         System.out.println(result);
     }
}
