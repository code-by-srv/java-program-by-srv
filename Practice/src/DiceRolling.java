 class DiceRolling {
     public static void main(String[] args) {

         for (int i=0;i<10;i++) {
             int random =(int) Math.ceil(Math.random()*6);
             System.out.println(random);
         }

     }
}
