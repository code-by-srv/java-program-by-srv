import java.util.Arrays;
import java.util.List;

class ListSwap {
     public static void main(String[] args) {
         List<Integer> intList = Arrays.asList(2,3,12,22,34,8,88);
         System.out.println(intList);

         swap(intList,2,5);
         System.out.println(intList);
     }
     public static void swap(List<Integer> list,int x,int y){
         int swap = list.get(x);
         list.set(x,list.get(5));
         list.set(y,swap);

     }
}
