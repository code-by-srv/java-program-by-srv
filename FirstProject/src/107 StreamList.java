import java.util.List;

class StreamList {
     public static void main(String[] args) {
         List<String> strList = List.of("Ram","Shyam","Ghanshyam","Baliram");

         strList.stream()
                 .forEach(list -> System.out.println(list));
     }
}
