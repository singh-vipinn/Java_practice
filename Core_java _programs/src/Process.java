
public class Process 
{

	public static void main(String[] args) 							//create main function
	{																// initialize variable
        String accountNumber="892858";
        double initialBalance=20000;
        
        Checking_Account sc=new Checking_Account(accountNumber,initialBalance);	//passing the values in argument variables
        sc.deposit(10000);														//calling the methods with passing values
        sc.withdraw(5000);
        sc.withdraw(80000);
	}
}
