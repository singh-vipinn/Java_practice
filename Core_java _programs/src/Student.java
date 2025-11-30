import java.util.Scanner;

public class Student extends Teacher implements Person
{

	@Override									 				//process of overriding fun
	public void speak() 										//Abstract method reused 
	{
		System.out.println("<<<<<<<<This is Students Class>>>>>>>>");
	}
	
	public static void main(String [] args) 
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks: ");
        double marks=sc.nextDouble();
        String grade=Grade(marks);
        System.out.println("Grade: " + grade);
        Student st=new Student();
        Teacher te=new Teacher();
        st.speak();
        te.speak();												//calling the child class function 
	}
}
