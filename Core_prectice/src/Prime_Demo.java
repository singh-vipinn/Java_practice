import java.util.Scanner;

public class Prime_Demo 
{
	public static void main(String[] args) 
	{
		{
	// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int no=sc.nextInt();
		int temp=0;
		for(int i=2; i<=no-1;i++)
		{
			if(no%i==0)
			{
				temp=temp+1;
			}
		}
			if(temp==no)
			{
				System.out.println(no+" is prime number");
			}
			else
			{
				System.out.println(no+" is not a prime number");
			}
			
		}
	}
}


