 class Course {

    static int maxCapacity;     // static variable declaration

    String courseName;          // Instance variable declaration
    int enrollment;
    String[] enrolledStudents = new String[maxCapacity]; // Array declaration

    static  {
        maxCapacity=100;
    }
     static void setMaxCapacity(int maxCapacity){
        Course.maxCapacity = maxCapacity;

     }
    void enrollStudents(String studentName){
        enrolledStudents[enrollment] = studentName;
        enrollment++;

    }
    public void unenrolledStudents(String studentName){
        System.out.println("Student name removed");

    }



}
