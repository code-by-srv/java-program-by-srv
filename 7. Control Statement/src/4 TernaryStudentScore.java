import java.util.Scanner;

class StudentScore {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Enter the marks ");
         int marks = input.nextInt();
         StudentScore grade = new StudentScore();
         String result = grade.marksGrade(marks);
         System.out.println("Marks of the student is "+result);

     }
     public String marksGrade(int marks){
         String grade = marks>80?"High":(marks>50?"Moderate":"low");
         return grade;
     }
}
