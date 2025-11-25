package OptionalClass;

import java.util.List;
import java.util.Optional;

class TestingOptional {
     public static void main(String[] args) {
         List<Integer> intList = List.of(2,4,5,1,8,9,32,43,56);

         Optional<Integer> summation = intList.stream()
                 .reduce((a,b) -> a + b);

            if (summation.isPresent()){
                System.out.println(summation.get());
            }
            else {
                System.out.println("list is empty");
            }
     }
}
/*
 If you are not using default Stream.reduce() method then in this case it will not
 return integer, it will return optional of integer. then you can use various
 static method to use reference of optional class like, get(), orElse(), or
 ifPresent().
 Even if we make our list empty then it will not throw NUllPointerException
 because of optional class.
 */