 package student;

public class Student {
    int RollNumber ;
    String Name ;
    String Department ;
    char Section ; 
//    CONSTRUCTOR
    public Student (int RollNumber ,String Name ,String Department,char section ) {
    	this.RollNumber= RollNumber ;
    	this.Name = Name;
    	this.Department =Department;
    	this.Section = section ;
    }
//    copy constuctor 
    public Student(Student obj) {
    	this.RollNumber= obj.RollNumber ;
    	this.Name =obj.Name;
    	this.Department =obj.Department;
    	this.Section = obj.Section ;
    }
//    DEFAULT constuctor
    public Student () {
    	this.RollNumber= 0 ;
    	this.Name = "unknown";
    	this.Department ="unknown";
    	this.Section = 'c' ;
    }
    public void studying (int No_of_hours  ) {
    	
    		System.out.println("the student is studing for "+ No_of_hours+ " hours"); 
	}
    public void playing() {
    	System.out.println("Student is playing");
    	
    }
    public void displayInfo() {
    	System.out.println("the name of the student is "+ Name );
    	System.out.println("the department is "+ Department + " the section is "+ Section);
    }
    public void  payFee() {
    	System.out.println("the student"+Name+"has paid the tution fee");
    }
    public static void  main(String args[]) {
    	Student student1 = new Student(1,"Rohan ","Ai",'c');
	    Student student3 = new Student(student1);
    	
//    	student1.Department= "AI"; this is over writing the previous data thats why commenting it 
//    	student1.Name = "Rohan";
//    	student1.RollNumber = 1;
//    	student1.Section = 'C';
	    student1.Section = 'f'; 
    	student1.displayInfo();
    	student1.playing();
    	student1.studying(5);
    	student3.displayInfo();
    	
    }

}

