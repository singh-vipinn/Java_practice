import java.util.Scanner;

public class Factorial_by_recurssion
{

	public static void main(String[] args)
	{															// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int no=sc.nextInt();
		System.out.println("Factorial of the number is:"+fact(no));
		
	}
	static int fact(int no)
	{
		if(no==0)
			return 1;  
		else
			
			return no*fact(no-1);
		
	}
}

