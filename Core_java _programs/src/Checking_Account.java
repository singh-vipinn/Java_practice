
public class Checking_Account extends Bank_Account
{

	public Checking_Account(String accountNumber,double balance) 			//creating function
	{
        super(accountNumber,balance);
    }
	
    @Override													//process of overriding method
    public void deposit(double amount) 							//// create deposit method
    {
        balance+=amount;
        System.out.println("Deposited "+amount+". New balance: "+balance);
    }
    
    @Override													//process of overriding method
    public void withdraw(double amount) 						// create withdraw method
    {															//apply if condition
        if (amount<=balance)
        {
            balance-=amount;
            System.out.println("Withdrew "+amount+". New balance: "+balance);
        } 
        else
        {
            System.out.println("Insufficient balance. Withdrawal cancelled...");
        }
    }
}
