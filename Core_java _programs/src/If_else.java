import java.util.Scanner;

public class If_else {

	public static void main(String[] args) 
	{
		int num1,num2;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers");
		num1=sc.nextInt();
		num2=sc.nextInt();
		
		if(num1>num2)
		{
			System.out.println("Num1 is greater="+num1);
		}
		else
		{
			System.out.println("Num2 is greater="+num2);
		}

	}

}
