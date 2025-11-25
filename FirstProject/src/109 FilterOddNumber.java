import java.util.List;

class FilterOddNumber {
     public static void main(String[] args) {
         List<Integer> intList = List.of(2,3,4,5,6,7,8,9);

         intList.stream()
                 .filter(number -> number % 2 == 1)
                 .forEach(num -> System.out.println(num));
     }
}
