import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CountryMap {
    public static void main(String[] args) {
        Map<String, String> mapName = new HashMap<>();
        mapName.put("India","New Delhi");
        mapName.put("China","Beijing");
        mapName.put("USA","W DC");
        mapName.put("England","London");
        mapName.put("Australia","Canberra");

        System.out.println("Enter the name of the country");
        Scanner input = new Scanner(System.in);
        String country = input.next();

        if (mapName.containsKey(country)){
            System.out.printf("Name of capital is %s: ",mapName.get(country));
        }
        else {
            System.out.println("We don't know the capital");
        }

    }
}
