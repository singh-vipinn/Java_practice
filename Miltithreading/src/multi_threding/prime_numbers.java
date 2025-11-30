package multi_threding;

public class prime_numbers extends Thread 
{

	public static void main(String[] args){ 
		
	}
		public void run()
		{
	        for(int i=1000;i>=1;i--)
	        {
	            boolean pri=true;
	            for(int j=2;j<i;j++)
	            	
	            {
	                if(i%j==0)
	                	
	                {
	                    pri=false;
	                    break;
	                }
	            }
	            
	            if(pri)
	            	
	            {
	                System.out.println(i);
	            }
	        }
		}
}



