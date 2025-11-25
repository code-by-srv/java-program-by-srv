import java.util.List;
import java.util.stream.Collectors;

 class TestingDistinct {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2,4,3,4,2,3,4,5,6,7,3,4,2,3);
        List<Integer> distinctNum = numbers.stream()
                                           .distinct()
                                           .collect(Collectors.toList());
        System.out.println(numbers);
        System.out.println(distinctNum);

    }
}
