import java.util.Scanner;

public class even_odd_demo 
{
	// TODO Auto-generated method stub
	public static void main(String[] args) 
	{
		int num=20;
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the integer values:");
		num=sc.nextInt();	
		if(num%2==0)
		{
			System.out.println("the number is even ");
		}
		else 
		{
			System.out.println("the number is odd");
		}
	}

}
