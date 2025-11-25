package Stream.Filter;

import java.util.List;
import java.util.function.Consumer;

public class FilterFruitList {
    public static void main(String[] args) {
        List<String> fruit = List.of("apple","banana","date","cherry");

        fruit.stream().forEach(new Consumer<String>() {
            @Override
            public void accept(String fruit) {

                System.out.println(fruit);
            }
        });

        fruit.stream().forEach(listFrt -> System.out.println(listFrt));
    }
}
/*
 Both are the same way to print stream of fruit.
 without any name method it's taking string and printing it.
 listFrt is argument(single) and sout is single line definition.
 */