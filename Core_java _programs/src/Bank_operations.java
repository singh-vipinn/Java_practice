//Q.4 Write a program to implement the process of bank to accept the user details (Bank name, Account type, Account Number, User name, password, and also the transaction, loan process) and display the output  
public class Bank_operations 
{
										//private data members 
	protected String password="Vipin@new";
											//public getter and setter methods
	String Bank_name,user_name,branch_name;
	private int ac_no,pin=666,bal=50000;
	int amount;
	
	public String getPassword()
	{
		return password;
	}
	public void setPassword(String password)
	{
		this.password = password;
	}
	public int getAc_no()
	{
		return ac_no;
	}
	public void setAc_no(int ac_no) 
	{
		this.ac_no = ac_no;
	}
	public int getBal() 
	{
		return bal;
	}
	public void setBal(int bal)
	{
		this.bal = bal;
	}
	public int getPin() 
	{
		return pin;
	}

}
	
	
	 

    
	
	


	
		
		
		
		
		
		
		
		
	
	


	









/*public void deposit() {  
    long amt;  
    System.out.println("Enter the amount you want to deposit: ");  
    amt = sc.nextLong();  
    balance = balance + amt;  
}  
 public void withdrawal() {  
        long amt;  
        System.out.println("Enter the amount you want to withdraw: ");  
        amt = sc.nextLong();  
        if (balance >= amt) {  
            balance = balance - amt;  
            System.out.println("Balance after withdrawal: " + balance);  
        } else {  
            System.out.println("Your balance is less than " + amt + "\tTransaction failed...!!" );  
        }  
}
*/
	

	

	

