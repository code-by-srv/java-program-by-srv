package MapInterface;

import java.util.HashMap;
import java.util.Map;

public class removeMethod {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        map.put("Ram",100);
        map.put("Shyam",80);
        map.put("Baliram",75);
        System.out.println(map.values());

        map.remove("Baliram");
        System.out.println(map.values());

        System.out.println(map.keySet());

        for (String key : map.keySet()) {
            System.out.printf("%s : %s \n",key,map.get(key));
        }
    }


}
