import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class CustomComparator {
    public static void main(String[] args) {
        List<String> strList = Arrays.asList("Lion","Deer","Zebra");
        System.out.println(strList);

        sortInDescending(strList);
        System.out.println(strList);

    }
    public static void sortInDescending(List<String> stringList){
        Collections.sort(stringList, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (o1.equals(02)){
                    return 0;
                }else if (o1.charAt(0)<o2.charAt(0)){
                    return -1;
                }else {
                    return 1;
                }
            }
        });
    }
}
 /*
 Comparator compare two strings o1 and o2, it returns 0 if(o1 = o2), return -1
 if(o1 < o2) and returns +1 if(o1 > o2)
  */