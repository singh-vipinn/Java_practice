//Q.1 Create an abstract class called "BankAccount"  with attributes such as account number and balance, and abstract methods called "deposit" and "withdraw".Create a subclass called "CheckingAccount" that inherits from BankAccount and implements the "deposit" and "withdraw" methods. Create an object of the CheckingAccount class and call both the "deposit" and "withdraw" methods.
public abstract class Bank_Account 					//creating abstract class
{
													//private data members 
	protected String accountNumber;					//initialize variable 
    protected double balance;
    public Bank_Account(String accountNumber,double balance)	//creating non abstract method 
    {
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    public abstract void deposit(double amount);					//abstract method
    public abstract void withdraw(double amount);
}