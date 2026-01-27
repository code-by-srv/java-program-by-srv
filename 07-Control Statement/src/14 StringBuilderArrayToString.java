 class ArrayToString {
     public static void main(String[] args) {
         String[] myStr = new String[]{"Phulera", "Sachiv", "Fakauli", "Bazaar"};

         StringBuilder sb = new StringBuilder();

         for (String str :myStr){
             sb.append(str).append(" ");
         }
         System.out.println(sb);
     }
}
