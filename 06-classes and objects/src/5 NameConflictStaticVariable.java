/* If there is a conflict of name, and we want to use static
variable then we use "class name" to resolve the name conflict.*/

class NameConflictStaticVariable {

    static int maxCapacity;      // static variable name is

    String courseName;
    int enrollments;

    static void setMaxCapacity(int maxCapacity) {   //local variable name is also maxCapacity
        NameConflictStaticVariable.maxCapacity = maxCapacity;
    }
}
