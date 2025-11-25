package CollectionInterface.List;

import java.util.Arrays;
import java.util.List;

class Swap {
     public static void main(String[] args) {
         List<Integer> intList = Arrays.asList(1,3,5,21,12,8);
         System.out.println(intList);

         swap(intList,1,5);
         System.out.println(intList);
     }
     public static void swap(List<Integer> list,int x,int y){
         int swap = list.get(x);
         list.set(1,list.get(y));
         list.set(5,swap);
     }
}
