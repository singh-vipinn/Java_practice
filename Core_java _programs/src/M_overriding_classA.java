
public class M_overriding_classA extends M_overriding_classB  
{

	public static void main(String[] args) 
	{
															// TODO Auto-generated method stub
		M_overriding_classA obj=new M_overriding_classA();
		
		obj.WithoutThirdVar(100,200);
		
		obj.WithThirdVariable(100, 90);	
	}
	
	@Override
    public void WithoutThirdVar(int a,int b)
	{
        System.out.println("<<<<<<<<<<< Method Overriding >>>>>>>>>>>>>");
        
        System.out.println("<<<<<<<<Without using third variable>>>>>>>>"); 
        System.out.println("Before swapping: a="+a+",b="+b);
        System.out.println("After swapping: a="+a+",b="+b);
		a=a+b;
	    b=a-b; 
	    a=a-b;
	}
	
}
