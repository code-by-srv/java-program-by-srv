 class Building {
    String name;
    String location;
    String colour;
    int noOfFloors;
    int noOfRooms;

     public Building(int noOfRooms, int noOfFloors, String colour, String location, String name) {
         this.noOfRooms = noOfRooms;
         this.noOfFloors = noOfFloors;
         this.colour = colour;
         this.location = location;
         this.name = name;
     }

     @Override
     public String toString() {
         final StringBuilder sb = new StringBuilder("Building{");
         sb.append("name='").append(name).append('\'');
         sb.append(", location='").append(location).append('\'');
         sb.append(", colour='").append(colour).append('\'');
         sb.append(", noOfFloors=").append(noOfFloors);
         sb.append(", noOfRooms=").append(noOfRooms);
         sb.append('}');
         return sb.toString();
     }

     public static void main(String[] args) {
         Building makan = new Building(8,4,"Grey","Malakpet","Anand Villa");
         Building bld = new Building(12,4,"grey","Patna","Ananad Villa");
         System.out.println(makan);
         System.out.println(bld);
     }
 }
