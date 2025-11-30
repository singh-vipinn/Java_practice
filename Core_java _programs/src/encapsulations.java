import java.util.Scanner;

public class encapsulations extends Bank_operations   // TODO Auto-generated method stub
{

	int string,newpin,newpassword;				//initialize all the variable that we going to required
	int choice;
	char ans;
	Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		encapsulations obj=new encapsulations();
		obj.ac();
		

	}
	public void ac()							//creating method to print all the declaration
	{
		System.out.println("Enter Your bank name:");
		Bank_name=sc.next();
		System.out.println("Enter your branch name:");
		branch_name=sc.next();
		System.out.println("Enter your name:");
		user_name=sc.next();
		System.out.println("Enter your ac number:");
		setAc_no(sc.nextInt());
		System.out.println("Enter your pin no:");
		newpin=sc.nextInt();
		System.out.println("Enter your password:");
		password=sc.next();
		
		if(newpin==getPin())					//apply if-else condition to check the condition
		{
			user_choice();
		}
		else
		{
			System.out.println("Invalid pin:");
		}
		
		if(password==getPassword())
		{
			getPassword();
		}
		else
		{
			System.out.println("Invalid password:");
		}
	}
	public void transaction()					//creating function for  balance
	{
		System.out.println("Enter your amount");
		amount=sc.nextInt();
		int bal=getBal();
		
		if(choice==2)
		{
			bal+=amount;
		}	
		else
		{
			bal-=amount;
		}
		setBal(bal);
	}
	
	public void loan() 							//creating loan method with attributes
	{
		System.out.print("Enter Loan Amount: ");
		double loanAmount=sc.nextDouble();
		System.out.print("Enter Annual Interest Rate(%): ");
		double annualInterestRate=sc.nextDouble();
		System.out.print("Enter Loan Duration (in years): ");
		int loanDurationYears=sc.nextInt();
		int numberOfMonths=loanDurationYears*12;
		double monthlyInterestRate=annualInterestRate/(12*100);
		double monthlyPayment=calculateMonthlyPayment(loanAmount,monthlyInterestRate,numberOfMonths);
		double totalInterest=calculateTotalInterest(monthlyPayment,numberOfMonths,loanAmount);
		System.out.println("Monthly Payment: "+monthlyPayment);
		System.out.println("Total Interest: "+totalInterest);
	}
	public static double calculateMonthlyPayment(double loanAmount,double monthlyInterestRate,int numberOfMonths) 
	{
		return (loanAmount*monthlyInterestRate)/(1-Math.pow(1+monthlyInterestRate,-numberOfMonths));
	}
	public static double calculateTotalInterest(double monthlyPayment,int numberOfMonths,double loanAmount) 
	{
		return (monthlyPayment*numberOfMonths)-loanAmount;
	} 
      
	public void user_choice()				//creating function for the user
	{										//apply do-wile condition
		do
		{
			System.out.println("1:check Balance\n2:Deposit\n3:Withdrawn\n4:loan");
			choice=sc.nextInt();
			switch(choice)
			{
			case 1:
				System.out.println("Hello "+user_name+"\nYour account balance is ="+getBal());
			break;
			case 2: 
				transaction();
			System.out.println("Hello "+user_name+"\nYour account balance is ="+getBal());
			break;
			case 3:
				transaction();
				System.out.println("Hello "+user_name+"\nYour account balance is ="+getBal());
			break;
			case 4:
				loan();
				break;								//break condition to stop the execution
			default:
				System.out.println("Invalid choice");
				break;
			}
			System.out.println("Do you want to carry on(y/n):");
			ans=sc.next().charAt(0);
			
		}while(ans=='y');
	    
	    
	}

}
