import java.util.Scanner;

public class Else_if {

	public static void main(String[] args)
	{
		int selling_price,cost_price,result;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your selling price");
		selling_price=sc.nextInt();
		System.out.println("Enter your cost price");
		cost_price=sc.nextInt();
		
		result=selling_price-cost_price;
		if(result==0)
		{
			System.out.println("Neither profit nor loss");
		}
		if(result>0)
		{
			System.out.println("Profit="+result);
		}
		if(result<0)
		{
			System.out.println("Loss="+(-result));
		}	
	

	}

}
