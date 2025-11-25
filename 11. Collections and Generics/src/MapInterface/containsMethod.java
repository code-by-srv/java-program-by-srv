package MapInterface;

import java.util.HashMap;
import java.util.Map;

public class containsMethod {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Ram",100);
        map.put("Shyam",80);
        map.put("Baliram",75);

        System.out.println(map.containsKey("Ram"));
        System.out.println(map.containsKey("Geeta"));
    }
}
/*
 With help of containsKey() method we can check whether the value is present or
 not corresponding to a key.
 */