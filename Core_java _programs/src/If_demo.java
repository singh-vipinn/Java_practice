import java.util.Scanner;

public class If_demo {

	public static void main(String[] args) 
	{
		int num,res;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		num=sc.nextInt();
		
		if(num>0)
		{
			res=num*num;
			System.out.println("The square is ="+res);
		}

	}

}
