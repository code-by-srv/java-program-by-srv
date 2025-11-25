
/* we have created a class name Car, but we cannot use this class
directly. for that we have to create an object of this class(Car)
 in the main method(psvm)*/
/* You cannot directly use class(Car) directly, use its reference (i.e. mycar)
 for further use of the class(car). mycar is the reference(or address)
  of the class(Car) */


 class Drive {
    public static void main(String[] args) {
       /* Car mycar = new Car();   // "mycar" is the reference of the class.
        mycar.addFuel(6);
        mycar.start();
        mycar.drive();
        System.out.println(mycar.getCurrentFuelevel());*/

        //returning in same class.
        Car swift = new Car();
        swift.addFuel(6);
        swift.start().drive();




    }


}
