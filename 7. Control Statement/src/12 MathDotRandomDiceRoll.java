 class DiceRoll {

    int roll(){
        double random = Math.random()*6;
        return (int) Math.ceil(random);
    }

     public static void main(String[] args) {
         DiceRoll dice = new DiceRoll();
         for (int i=0;i<100;i++){
             System.out.println(dice.roll());
         }
     }
}
/* Math.random generates random value from (0 to 1). multiply by 6 to get dice value
 between 0 to 6 . force convert double into integer.
 */