
public class Obj_demo
{
    String color;
	int age;
 void intonj(String c, int a)
	{
		color=c;
		age=a;
	}
	 void display()
	{
		System.out.println(color+" "+age);
	}
	 public static void main(String[] args)
	 {
		 Obj_demo buzo= new Obj_demo();
		 buzo.intonj("black",10);
		 buzo.display();
	 }

}
 



