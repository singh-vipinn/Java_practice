import java.util.Scanner;

public class Swap_2_3no_demo {

	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the two numbers:");
		int num = sc.nextInt();
		int num2=sc.nextInt();
		// TODO Auto-generated method stub
		int a=20,b=30;
		int num1 ,t;
		t=a;
		a=b;
		b=t;
		System.out.println("value of a:"+a);
		System.out.println("value of b:"+b);
	}

}
