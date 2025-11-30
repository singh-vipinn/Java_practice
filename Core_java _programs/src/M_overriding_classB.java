
public class M_overriding_classB 
{

	public static void main(String[] args){
		
	}																// TODO Auto-generated method stub
		public void WithoutThirdVar(int a,int b)
		    {
		        System.out.println("Without using third variable");
		        System.out.println("Before swapping: a="+a+",b="+b);
		        a=a+b;
		        b=a-b;
		        a=a-b;
		        System.out.println("After swapping: a="+a+",b="+b);
		    }
		 
		 public void WithThirdVariable(int a,int b) 
		    {
		        System.out.println("<<<<<<<<<Using third variable<>>>>>>>>>>");
		        System.out.println("Before swapping: a="+a+",b="+b);
		        int temp=a;
		        a=b;
		        b=temp;
		        System.out.println("After swapping: a="+a+",b="+b);
		    }
		}

	



