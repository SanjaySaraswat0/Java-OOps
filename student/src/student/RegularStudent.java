package student;

public class RegularStudent extends Student {
	int attend_per;
	String class_room;
	 public RegularStudent (int RollNumber ,String Name ,String Department,char section,int attend_per,String class_room ) {
		 super(RollNumber,Name,Department,section);
		 this.attend_per=attend_per;
		 this.class_room=class_room; 
	 }
	 public void submitAssignment() {
		 System.out.println("The Student has submmited the assignemant in hard copy");
	 }
	 public RegularStudent() {
		 
	 }
	 public void payFee() {
		 super.payFee();
		 System.out.println("The Student in class room "+ class_room +"has submmited the tution fee and the platform fee lab fee and library fee" );
	 }
     public void displayInfo() {
    	 super.displayInfo();
	
}
}
