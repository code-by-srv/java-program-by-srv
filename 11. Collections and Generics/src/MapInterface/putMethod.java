package MapInterface;

import java.util.HashMap;
import java.util.Map;

public class putMethod {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Ram",100);
        map.put("Tom",26);
        map.put("Som",74);
        map.put("Shyam",80);

        System.out.println(map.size());
        System.out.println(map.get("Tom")); //gives value corresponding to key.
    }
}
/*
 Map stores key-value in pairs. put() method, takes a object and its key
 as the argument. keys are unique but multiple key can point to the same
 value.
 get() method returns value corresponding to its key.
 */