package student;

public class OnlineStudent extends Student  {
	String platform ;
	int internetsp;
	public OnlineStudent (int RollNumber ,String Name ,String Department,char section,String platform,int internetsp ) {
		 super(RollNumber,Name,Department,section);
		 this.platform = platform;
         this.internetsp= internetsp;
	}
	 public void payFee() {
		 super.payFee();
		 System.out.println("The Student in class room "+ platform +"has submmited the online fee the internet speed is  "+internetsp);
	 }

}
