import java.util.Scanner;

class School
{
	String name,pass,uname,sub,std,tid,sname,fname,clss,sid,spass;
	Scanner s=new Scanner(System.in);
	double salary,result;
	int p1,p2,I,I2,I3,I4,op1,op2,op3,op4;

	School()
	{
	 salary=0;
	 p1=0;
	 p2=0;
	 I=0;
	 I2=0;
	 I3=0;
	 I4=0;
	 op1=0;
	 op2=0;
	 op3=0;
	 op4=0;
	}
	
	 void account()
	    {

	
			System.out.println(">>REGISTRATION:");
			System.out.println("ENTER Details:");
			System.out.print("NAME : ");
			name=s.nextLine();
			System.out.print("USERNAME : ");
			uname=s.nextLine();
			System.out.print("PASSWORD : ");
			pass=s.nextLine();
			
			System.out.println("ACCOUNT CREATED SUCCESSFULLY! ");
	    }
	 void taccount()
		{

			System.out.print("ENTER EMP ID : ");
			tid=s.nextLine();
			System.out.print("NAME : ");
			name=s.nextLine();
			System.out.print("SUBJECT : ");
			sub=s.nextLine();
			System.out.println("SALARY : "+salary);
			System.out.print("STUDENT : ");
			std=s.nextLine();
			System.out.println("done");
			
		}
		void tsalary()
		{
			System.out.println("ENTER EMP ID : "+tid);
			System.out.println("NAME : "+name);
			System.out.println("SUBJECT : "+sub);
			System.out.println("STUDENT : "+std);
			System.out.println("ENTER SALARY : ");
			double sal=Double.parseDouble(s.nextLine());
			salary+=sal;
			System.out.println("SALARY : "+salary);
			System.out.println("ok..Task complete!");
			
			
		}
		 void student()
			{

				System.out.print("ENTER Student ID : ");
				sid=s.nextLine();
				System.out.print("ENTER Name : ");
				name=s.nextLine();
				System.out.print("ENTER Surname : ");
				sname=s.nextLine();
				System.out.print("ENTER Father Name : ");
				fname=s.nextLine();
				System.out.print("ENTER Class : ");
				clss=s.nextLine();
				System.out.print("PASSWORD : ");
				spass=s.nextLine();
				System.out.println("Student Added Successfully....");
			
			}
		 
		 
		@Override
		public String toString() {
			// TODO Auto-generated method stub
			
			return "\t|"+tid+"\t|"+name+"\t|"+sub+"\t\t|"+std+"\t\t|"+salary+"\t|";
		}
   
	
}
class Teacher
{
	String Tname,Tuser,Tpass;
	Scanner t=new Scanner(System.in);
	void treg()
	 {
			System.out.print("NAME : ");
			Tname=t.nextLine();
			System.out.print("USERNAME : ");
			Tuser=t.nextLine();
			System.out.print("PASSWORD : ");
			Tpass=t.nextLine();
			
			System.out.println("ACCOUNT CREATED SUCCESSFULLY! ");
	 }	
}



