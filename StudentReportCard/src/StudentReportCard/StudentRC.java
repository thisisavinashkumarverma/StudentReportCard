package StudentReportCard;

import java.util.Scanner;

public class StudentRC {
	
	static Scanner sc=new Scanner(System.in);
	
	static int[] rollno=new int[3];
	static String [] name=new String[3];
	static int[] hindi=new int[3];
	static int[] english=new int[3];
	static int[] maths=new int[3];
	static int[] science=new int[3];
	static int[] social_science=new int[3];
	
	
	public static void main(String[] args) {
		Ask();
		
	}
	
	static void Ask() {
		System.out.println("Welcome");
		System.out.println("Enter Hello To Continue");
		String a=sc.next();
		if(a.equals("hello") ) {
			System.out.println("Designation  :");
			System.out.println("1.  Teacher");
			System.out.println("2.  Student");
			System.out.println("3.  Exit");
			System.out.println("Select Your Selection  :");
			int select =sc.nextInt();
			check(select);
		}
		else {System.out.println("Something went wrong");
		Ask();
		}
		
		
		
	}
	
	static void check(int select) {
		
		if(select==1) {
			
			teacherLogin();
			
			
			
			
		}
		else if(select==2) {
			checkMarks();
			
			
			
		}
		else if(select==3) {
			System.out.println("Thank You for Visiting");
			System.exit(0);
			Ask();
		}
	}
	
	static void teacherLogin() {
		System.out.println("****************************************************************");
		System.out.println("_______________________________LOGIN_____________________________");
		System.out.println("****************************************************************");
		System.out.print("Enter Your Teacher's ID  :    ");
		String id=sc.next();
		System.out.print("Enter Your Password  	 :    ");
		String pass=sc.next();
		if(id.equals("Avinash") && pass.equals("Avi@123")) {
			System.out.println("         ");
		System.out.println("Login Successfull ✅");
		
		System.out.println("________________________________________________________________");
			enterMarks();
		}
		else {
			System.out.println("****************************************************************");
			System.out.println("Invalid ID or Password ❌");
			System.out.println("****************************************************************");
		System.out.println("Retry");
			teacherLogin();
	}
	}
	static void enterMarks() {
		
		System.out.println("Enter Student Details And Marks  :");
		
		
		for(int i=0; i<=2;i++) {
			
			System.out.println("________________________________________________________________");

			System.out.println("Enter Student Details of Student " +(i+1));
			System.out.println("****************************************************************");
			System.out.print("Enter Student's rollNo  : ");
			rollno[i]=sc.nextInt();
			System.out.print("Enter Student's Name    : ");
			name[i]=sc.next();
			System.out.println("****************************************************************");
			System.out.println("Enter Marks Obtained in Subjects   :-");
			System.out.print("Hindi Marks			:  ");
			hindi[i]=sc.nextInt();
			System.out.print("English Marks			:  ");
			english[i]=sc.nextInt();
			System.out.print("Maths. Marks			:  ");
			maths[i]=sc.nextInt();
			System.out.print("Science Marks			:  ");
			science[i]=sc.nextInt();
			System.out.print("Social Science Marks		:  ");
			social_science[i]=sc.nextInt();
			
		}
		
		System.out.println("   ");
		System.out.println("Marks Uploded Sucessfully  ");
		System.out.println("****************************************************************");
		System.out.println("You can Check Here Your Uploded Marks  ");
		
		checkMarks();
	}
	

	
	
	static void checkMarks() {
		System.out.print("Enter Student's Roll No.		:   ");
		int roll=sc.nextInt();
		
		for(int i=0; i<=2;i++) {
			
			if(rollno[i]==roll) {
				displayReport(i);
			}
		}
		Ask();
	}
	
	static void displayReport(int i) {
		System.out.println("                                                       ");
		System.out.println("                                                       ");

		System.out.println("******************************Report Card***********************");
		System.out.println("***************************Student Details**********************");
		System.out.println("                                                       ");
		System.out.println("Student Name			:  "+name[i]);
		System.out.println("                                                       ");
		System.out.println("Roll no.				:  "+rollno[i]);
		System.out.println("                                                       ");
		System.out.println("                                                        ");
		System.out.println("________________________________________________________________");
		System.out.println("*******************Your Scored In Subjects**********************");
		System.out.println("                                                       ");
		System.out.println("Hindi				:  "+hindi[i]);
		System.out.println("                                                       ");
		System.out.println("English				:  "+english[i]);
		System.out.println("                                                       ");
		System.out.println("Mathematics			:  "+maths[i]);
		System.out.println("                                                       ");
		System.out.println("Science				:  "+science[i]);
		System.out.println("                                                       ");
		System.out.println("Social Science			:  "+social_science[i]);
		System.out.println("                                                       ");
		System.out.println("                                                       ");
		System.out.println("________________________________________________________________");
		System.out.println("                                                       ");
		
		int Total=hindi[i]+english[i]+maths[i]+science[i]+social_science[i];
		double avg= Total/5.0;
		String percentage= avg+"%";
		String grade=gradecalc(avg);
		
		System.out.println("Total Marks 		   	:"  + "500" );
		System.out.println("Total Marks Obtained   		:"  + Total );
		System.out.println("Percentage   			:"  + percentage );
		System.out.println("Grade   				:"  + grade );
		System.out.println("                                                       ");
		System.out.println("________________________________________________________________");
		if(hindi[i]<33 || english[i]<33 || maths[i]<33 || science[i]<33 || social_science[i]<33 ) {
			System.out.println("You are Fail");
			System.out.println("                                                       ");
			System.out.println("________________________________________________________________");

		}
		else {System.out.println("You are Pass");}
		System.out.println("                                                       ");
		System.out.println("________________________________________________________________");
		
		
		
	}
	
	static String gradecalc(double avg) {
		
		if (avg>=90) return "A+";
		else if(avg>=80) return "A";
		else if(avg>=60) return "B";
		else if (avg>=50) return "C";
		else if (avg>=40) return "D";
		else if(avg<=33) return "F";
		return null;
		
		
		}
	
	
}
