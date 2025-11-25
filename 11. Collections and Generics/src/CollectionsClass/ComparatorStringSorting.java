package CollectionsClass;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class ComparatorStringSorting {
    public static void main(String[] args) {
        List<String> strList = Arrays.asList("ram","Mohan","Laddu");
        System.out.println(strList);

        sortInAscending(strList);
        System.out.println(strList);

    }
    public static void sortInAscending(List<String> stringList){
        Collections.sort(stringList, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (o1.equals(o2)){
                    return 0;
                } else if (o1.charAt(0)<o2.charAt(0)){
                    return -1;
                }else {
                    return +1;
                }
            }
        });
    }

}
