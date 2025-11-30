
public class class2 {


	public static void main(String[] args) 
	
	{}
	
	private int num;		
	public class2()
		{
			System.out.println("From class 2");
			System.out.println("Num="+num);
		}
		
		public void disp()
		{
			System.out.println("Num="+num);
		}
		
		public void calc(int num)
		{
			this.num=num;
	

			class2 obj=new class2();
			obj.calc(10);
			obj.disp();
	}

}

