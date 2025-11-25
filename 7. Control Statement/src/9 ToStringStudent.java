 class StudentClass {

    String name;
    String section;
    int age;
    int height;

     public StudentClass(String name, String section, int age, int height) {
         this.name = name;
         this.section = section;
         this.age = age;
         this.height = height;
     }

     @Override
     public String toString() {
         return "Students Details:{name:" + name
                 + ", section:" + section
                 + ", age:" + age
                 + ", height:" + height + ",}";
     }

     public static void main(String[] args) {

         StudentClass student = new StudentClass("saurav","10A",30,6);

         System.out.println(student);

     }
 }
/*
  If you directly print the object's reference of the class without writing the
  toString() method , then only hash code of that object will be printed.
  But once you print the object's reference after generating/writing toString() method
  then strings of instance variables in concatenated form along with argument value will
  be printed.
 */