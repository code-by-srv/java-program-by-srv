 class CarFinal {

    final int noOfWheels;
    final String model;
    final String engineInLiter;

     public CarFinal(int noOfWheels, String model, String engineInLiter) {
         this.noOfWheels = noOfWheels;
         this.model = model;
         this.engineInLiter = engineInLiter;
     }

     @Override
     public String toString() {
         return "CarFinal{" +
                 "noOfWheels=" + noOfWheels +
                 ", model='" + model + '\'' +
                 ", engineInLiter='" + engineInLiter + '\'' +
                 '}';
     }

     public static void main(String[] args) {
         CarFinal car = new CarFinal(4,"nexon","5L");
         System.out.println(car.toString());

     }
 }
