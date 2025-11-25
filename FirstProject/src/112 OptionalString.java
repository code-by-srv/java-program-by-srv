import java.util.Optional;

class OptionalString {
     public static void main(String[] args) {
         System.out.println(toOptional(null));
         System.out.println(toOptional(" "));
         System.out.println(toOptional("Ram"));

     }
     public static Optional<String> toOptional(String str){
         if (str==null || str.isEmpty()){
             return Optional.empty();
         }
         return Optional.of(str.toUpperCase());
     }
}
/*
 Our method take String str as input and returns Optional str as output.
 */