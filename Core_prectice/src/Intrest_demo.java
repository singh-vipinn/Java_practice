import java.util.Scanner;

public class Intrest_demo {

	public static void main(String[] args) 
	{
														// TODO Auto-generated method stub
		int p,r,n;
		int simple_intrest;
		 Scanner sc=new Scanner(System.in);
		
		 System.out.println("Please enter the princple amount:");
		 p=sc.nextInt();
		 System.out.println("Please enter the rate of intrest :");
		 r=sc.nextInt();
		 System.out.println("Please enter the no of year :");
		 n=sc.nextInt();
		 
		 simple_intrest=(p*r*n)/100;
		 System.out.println("the simple intrest is="+simple_intrest);
	}
}
		 