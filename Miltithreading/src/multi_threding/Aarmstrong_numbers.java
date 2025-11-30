package multi_threding;

public class Aarmstrong_numbers extends Thread
{

	public static void main(String[] args){
				
	}
		
		 public void run() 
		 {
		 
		        for(int i=1;i<=1000;i++)
		        {
		            int temp=i;
		            int sum=0;
		            while(temp>0)
		            	
		            {
		                int digit=temp%10;
		                sum+=digit*digit*digit;
		                temp/=10;
		            }
		            
		            if(i==sum)
		            	
		            {
		                System.out.println(i);
		            }
		        }

		 }
}
