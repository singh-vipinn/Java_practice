import java.util.Scanner;

public class Combine_demo 
{

	public static void main(String[] args)
    {
		Scanner sc=new Scanner(System.in);
		System.out.println("Number:");
		
		int Number=0;
		try {
			
		} catch (Exception e) 
		{
			
			e.printStackTrace();
		}
		
		if(Number%5==0)
			System.out.println("Fizz");
		
		else if(Number%3==0)
			System.out.println("Buzz");
		
		else if(Number%5==0 && Number%3==0)
			System.out.println("FizzBuzz");
		else
			System.out.println("Number");
			

	}

}
