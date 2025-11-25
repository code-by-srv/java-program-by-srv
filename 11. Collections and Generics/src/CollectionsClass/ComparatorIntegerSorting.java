package CollectionsClass;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorIntegerSorting {
    public static void main(String[] args) {
        List<Integer> intList = Arrays.asList(3,50,18,12);
        System.out.println(intList);

        sortInAscending(intList);
        System.out.println(intList);


    }
    public static void sortInAscending(List<Integer> IntegerList){
        Collections.sort(IntegerList, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                if (o1==o2){
                    return 0;
                } else if (o1<o2) {
                    return -1;
                }else {
                    return +1;
                }
            }
        });
    }
}
