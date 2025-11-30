import java.util.Scanner;

public class If_demo {

	public static void main(String[] args) 
	{
													// TODO Auto-generated method stub
      int num, res;
      Scanner sc=new Scanner(System.in);
     System.out.println("enter the number:");
     num=sc.nextInt();
     if(num>0) 
     {
    	 res=num*num;
    	 System.out.println("the square is="+res);
     }
     
	}

}
