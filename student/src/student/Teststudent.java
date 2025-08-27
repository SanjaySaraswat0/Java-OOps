package student;

public class Teststudent {
	   public static void  main(String args[]) {
	    	Student student1 = new Student(1,"Rohan ","Ai",'c');
		    Student student3 = new Student(student1);
		    RegularStudent rs = new RegularStudent(1,"priya","AIML",'G',80,"h5");
		    OnlineStudent os = new OnlineStudent(2,"Sanjay","AI",'c',"Motion",300);
		    HostelStudent hs = new HostelStudent(1,"priya","AIML",'G',80,"h5","arya");
//	
		    rs.payFee();
//		    rs.displayInfo();
//		    os.payFee();
//		    os.displayInfo();
		    hs.payFee();
		    System.out.println(hs.Name);
		    
//		    in above to line we want to excess the private name from student class but we can not excass this 
//		    System.out.println(student.Name)
//	    	student1.Name = "abc"
//	    	student1.Department= "AI"; this is over writing the previous data thats why commenting it 
//	    	student1.Name = "Rohan";
//	    	student1.RollNumber = 1;
//	    	student1.Section = 'C';
//	    	student1.displayInfo();
//	    	student1.playing();
//	    	student1.studying(5);
//	    	student3.displayInfo();
//	    	
	    }
}
