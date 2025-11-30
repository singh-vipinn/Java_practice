import java.util.Scanner;

public class Scanner_demo
{

	public static void main(String[] args) 
	{
															// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your name:");
		String name=sc.next();
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		System.out.println("Enter your gender:");
		char gender=sc.next().charAt(0);
		System.out.println("Enter your phoneno:");
		long phoneno=sc.nextLong();
		
		System.out.println("<<<<<<<<<<<<<<<<<Information>>>>>>>>>>>>>>>>>");
		System.out.println("name:"+name);
		System.out.println("age:"+age);
		System.out.println("gender:"+gender);
		System.out.println("phoneno:"+phoneno);
	}

}
