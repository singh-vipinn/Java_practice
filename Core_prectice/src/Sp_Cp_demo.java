import java.util.Scanner;

public class Sp_Cp_demo {

	public static void main(String[] args) 
	{
														// TODO Auto-generated method stub
		int selling_price, cost_price,result;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your selling price:");
		selling_price=sc.nextInt();
		System.out.println("Enter your cost price:");
		cost_price=sc.nextInt();
		result=selling_price-cost_price;
		
		if(result==0)
		{
			System.out.println("Neither get profit nir loss");	
		}
		if(result>0)
		{
			System.out.println("the profit is="+result);
		}
		if(result<0)
		{
			System.out.println("the loss is="+result);
		}
	}

}
