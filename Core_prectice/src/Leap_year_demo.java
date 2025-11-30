import java.util.Scanner;

public class Leap_year_demo {

	public static void main(String[] args) 
	{
												// TODO Auto-generated method stub
		int year=2019;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the any calender year:");
		year=sc.nextInt();
		if(year%400==0||year%4==0&&year%100!=0)
		{
			System.out.println("The number is leap year");
		}
		else
		{
			System.out.println("the number is not leap year");
		}
	}
}
