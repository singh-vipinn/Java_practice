import java.util.Scanner;

public class Table_demo {

	public static void main(String[] args) 
	{
												// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number that you want to print table:");
		int no=sc.nextInt();
		for(int i=1;i<=10;i++)
		{
			System.out.println(no+"*"+i+"="+no*i);
		}
	}

}
