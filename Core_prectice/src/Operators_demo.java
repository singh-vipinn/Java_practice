import java.util.Scanner;

public class Operators_demo {

	public static void main(String[] args) 
	{
		String choose,sym;													// TODO Auto-generated method stub
		int n1=10, n2=20, res;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers:");
		n1=sc.nextInt();
		n2=sc.nextInt();
		System.out.println("Choose the symbols:(+,-,*,/,%)");
		sym=sc.next();
		res=n1+n2;
		System.out.println("The Additions of number is:"+res);
		res=n1-n2;
		System.out.println("The Subtraction of number is:"+res);
		res=n1*n2;
		System.out.println("The multiplication of number is:"+res);
		res=n1/n2;
		System.out.println("The division of number is:"+res);
		res=n1%n2;
		System.out.println("The moduls of number is:"+res);
	}

}
