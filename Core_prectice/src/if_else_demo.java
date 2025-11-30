import java.util.Scanner;

public class if_else_demo {

	public static void main(String[] args) 
	{
															// TODO Auto-generated method stub
		int num1,num2;
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter two numbers:");
			num1=sc.nextInt();
			num2=sc.nextInt();
			if(num1>num2)
			{
				System.out.println("num1 is greater="+num1);
			}
			else
			{
				System.out.println("num2 is greater="+num2);
				
			}
	}

}  
