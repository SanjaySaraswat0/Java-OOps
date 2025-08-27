package Exam;
import student.Student;
public class Examstudent extends Student {
	public static void main (String args[]) {
    Student s1 = new Student(5,"Priya","Aiml",'c');
    Examstudent obj = new Examstudent();
   obj.Department = "cs";
//   here because of default we cannot excess the section in sub class Examstudent 
//   obj.Section = 'e';
}
}
   