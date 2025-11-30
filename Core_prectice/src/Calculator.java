import java.util.Scanner;

public class Calculator 
{

	public static void main(String[] args) 
	{
		String yn;
		do
		{															// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		int number1=sc.nextInt();
		System.out.println("Enter second number:");
		int number2=sc.nextInt();
		System.out.println("Enter symbols(+,-,*,/,%):");
		String sym=sc.next();
		
		int res;
		switch(sym)
		{
		case "+":
			res=number1+number2;
			System.out.println("Addition is:"+res);
			break;
			
		case "-":
			res=number1-number2;
			System.out.println("Subtraction is:"+res);
			break;
			
		case "*":
			res=number1*number2;
			System.out.println("Multiplication is:"+res);
			break;
			
		case "/":
			res=number1/number2;
			System.out.println("Division is:"+res);
			break;
			
		case "%":
			res=number1%number2;
			System.out.println("Modulus is:"+res);
			break;
			
		default:
			System.out.println("Invalid symbol");
			break;
				
		}
		System.out.println("Do you want to continue press(y/n):");
		yn=sc.next();
		}while(yn.equals("y")||yn.equals("Y"));
	}

}

