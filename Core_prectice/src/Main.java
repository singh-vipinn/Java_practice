
import java.util.*;
// Write your first java program.
//public class Java_demo {     //this is the java class
//	public static void main(String[] args) {        //this is the main function of java
//		System.out.println("Hello world this is my first java program:");     //This is the print function in java
//	}
//}

//Functions/method in java
//	void main() {
//		//function body
//	}
// class in java
//	class Main{
//		void main() {
//			//method body
//		}
//	}

//java output.
//System.out.print("Hello world");

//java variables 
//a=20,b=10;
//perimeter=2*(a+b)
//a and b are the variables and the 2 is constant witch is not change
//public class Main{
//public static void main(String[] args) {
//String name="Tony Stark";
//String name1="Hare krishn";
//String name2="Radhe Radhe";
//int age=47;
//int age1=23;
//int age2=34;
//}
//}
//Take the input from the user.
//public class Main{
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		String name=sc.nextline();
//		System.out.println(name);
//	}
//	
//}
// class Main{
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the values:");
//		int a=sc.nextInt();
//		int b=sc.nextInt();
//		int sum= a+b;
//		System.out.println(sum);
//	}
//}
 class Main{
//public static void main(String [] args) {
//	Scanner sc=new Scanner(System.in);
//	System.out.println("Enter the name:");
//	String name=sc.nextLine();
//	System.out.println(name);
//}
//	 public static void main(String[] args) {
//		 Scanner sc=new Scanner(System.in);
//		 System.out.println();
//		 int a=sc.nextInt();
//		 int b=sc.nextInt();
//		 int sum=a+b;
//		 System.out.println(sum);
//	 }
	 
//	 public static void main(String[] args) {
//		 Scanner sc=new Scanner(System.in);
//		 System.out.println("Enter the age: ");
//		 int age=sc.nextInt();
//		 if(age>18) {
//			 System.out.println("adult");
//		 }else {
//			 System.out.println("not adult");
//		 }
//	 }
	 
//	 public static void main(String[] args) {
//		 Scanner sc=new Scanner(System.in);
//		 int x=sc.nextInt();
//		 if(x%2==0) {
//			 System.out.println("Even");
//		 }else {
//			 System.out.println("odd");
//		 }
//	 
//	 }
	 
//	 public static void main(String[] args) {
//		 Scanner sc=new Scanner(System.in);
//		 System.out.println("Enter the values:");
//		 int a=sc.nextInt();
//		 int b=sc.nextInt();
//		 if(a==b) {
//			 System.out.println("equal");
//		 }else if(a>b) {
//			 System.out.println("grater");
//		 }else {
//			 System.out.println("not grater");
//		 }
//			
//	 }
	 
//	 public static void main(String[] args) {
//		 Scanner sc=new Scanner(System.in);
//		 System.out.println("Enter the number to check the condition:");
//		 int button=sc.nextInt();
//		 if(button==1) {
//			 System.out.println("Hello");
//		 }else if(button==2) {
//			 System.out.println("Namaste");
//		 }else if(button==3) {
//			 System.out.println("Bonjour");
//		 }else {
//			 System.out.println("Invalid input");
//		 }
//	 }
	 
	 //write the java program to make calculator
//	 public static void main(String[] args) {
//		 Scanner sc=new Scanner(System.in);
//		 System.out.println("Enter the the values:");
//		 int a=sc.nextInt();
//		 int b=sc.nextInt();
//		 String symb=sc.next();
//		 int res = 0;
//		 switch(symb) {
//		 case "addition": 
//			 System.out.println(res);
//			 res=a+b;
//			 break;
//		 case "substration":
//			 System.out.println(res);
//			 res=a-b;
//			 break;
//		 case "Division":
//			 System.out.println(res);
//			 res=a/b;
//			 break;
//		 case "Multiplication":
//			 System.out.println(res);
//			 res=a*b;
//			 break;
//			 
//		 case "Defalut":
//			 System.out.println("enter the invalid symbols");
//			 break;
//		 
//		 }
//	 }
//		 public static void main(String[] args) {
//			 int num,res;
//			 Scanner sc=new Scanner(System.in);
//			 System.out.println("Enter the values:");
//			 num =sc.nextInt();
//			 if(num>0) {
//				 res=num*num;
//				 System.out.println("The quare of number is:"+res);
//			 }
//		 }	 
	 	 
//	 public static void main(String[] arsg) {
//		 int selling_price,cost_price,result;
//		 Scanner sc=new Scanner(System.in);
//		 System.out.println("Enter your selling price:");
//		 selling_price=sc.nextInt();
//		 System.out.println("Enter your cost price:");
//		 cost_price=sc.nextInt();
//		 result=selling_price-cost_price;
//		 if(result==0) {
//			 System.out.println("neither get profit nor loss:"+result);
//		 }if(result>0) {
//			 System.out.println("Profit"+result);
//		 }if(result<0) {
//			 System.out.println("loss"+(-result));
//		 }
////	 }
//	 
//	 public static void mai(String[] args) {
//		 int year=2016;
//		 if((year%400==0||year%4==0&&year%100!=0)) {
//			 System.out.println("leap year");
//		 }else
//		 {
//			 System.out.println("not a leap year");
//		 }
//	 }
	 
//	 public static void main(String[] args) {
//		 int a=10,b=20;
//		 int t;
//		 t=a;
//		 a=b;
//		 b=t;
//		 System.out.println("A is:"+a);
//		 System.out.println("B is:"+b);
//	 }
	 
//	 public static void main(String[] args) {
//		int a=10,b=67;
//		a=a^b;
//		b=a^b;
//		a=a^b;
//		System.out.println("A is:"+a);
//		System.out.println("B is:"+b);
//	 }
//	 static int fact=1;
//	 public static void main(String[] args) {
//		 Scanner sc=new Scanner(System.in);
//		 System.out.println("Enter the number:");
//		 int no=sc.nextInt();
//		 Main obj=new Main();
//		 System.out.println("factorial of "+no+" is:" +fact);
//	 }
//	 void calsFact(int no) {
//		 if(no>=1) {
//			 fact=fact*no;
//			 calsFact(no-1);
//		 }
//	 }
//	  public static void main(String[] args) {
//		  int no=54321, rem, rev=0;
//		  while(no!=0) {
//			  rem=no%10;
//			  rev=rev*10+rem;
//			  no=no/10;
//		  }
//		  System.out.println(rev);
//	  }
	 
//	 public static void main(String[] rags) {
//		 StringBuffer sb=new StringBuffer("Software testing material");
//		 System.out.println(sb.reverse());
//	 }
	 
	 public static void main(String[] args) {
		 int no=3553,rem,rev=0;
		 int temp=no;
		 while(no!=0) {
			 rem=no%10;
			 rev=rev*10+rem;
			 no=no/10;
		 }if(temp==rev) {
			 System.out.println(temp+":is palindrome number");
		 }else
		 {
			 System.out.println(temp+":is not a plindrome number");
		 }
	 }
}
			 
		 
	 
		 

 