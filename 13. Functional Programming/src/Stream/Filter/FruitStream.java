package Stream.Filter;

import java.util.List;

public class FruitStream {
    public static void main(String[] args) {
        List<String> fruit = List.of("apple","banana","cherry","date");

        fruit.stream()
                .filter(Flist -> Flist.endsWith("e"))
                .forEach(newList -> System.out.println(newList));
    }
}
/*
 argument name can be taken anything but, it must be same in a single method
 but, it can be different in different methods.
 filter method returns boolean, if true then forEach loop will execute and false
 then it stops the execution.
 forEach method is a terminal method means it does not return anything. So it
 will stop the operation to execute further. It is necessary to write the
 terminal method, because body will execute only if the terminal method is
 called.

 filter() method checks each element and keeps only those element for which the
 condition returns true. The others are discarded.

 forEach() is a terminal operation – it triggers the execution of the
 stream pipeline and performs the given action (printing here) on each element.

 Without a terminal method, intermediate operations like filter() won’t run,
 because streams are evaluated lazily.
*/
