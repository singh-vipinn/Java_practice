
public class Method_overloading 
{

	public static void main(String[] args) 
	{
	
		Method_overloading obj=new Method_overloading();
		obj.grt(0, 0);
		obj.grt (4,6);
		obj.grt(42,64);
		obj.grt( 42,64,86);
		
	
				System.out.println("The greater between 4 and 6 is: "+ grt(4, 6));
			     
			    System.out.println("The greater between 42 and 64 is: " + grt(42, 64));
			     
			    System.out.println("The greater between 42, 64 and 86 is: "+ grt(42, 64 , 86));
	 }
			   
			  public static int grt(int num1, int num2)
			  {
			    if (num1 > num2)
			       return num1;
			    else 
			       return num2;
			  }
			   
			  public static double grt(double num1, double num2)
			  {
			    if (num1 > num2)
			       return num1;
			    else
			       return num2;
			  }
			   
			  public static double grt(double num1, double num2, double num3)
			  {
			    return grt( grt( num1,num2 ), num3 );
			  }
}






