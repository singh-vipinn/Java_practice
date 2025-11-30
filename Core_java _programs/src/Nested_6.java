import java.util.Scanner;

public class Nested_6 {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);	
		
		System.out.print("Enter Rows = ");
		int rows = sc.nextInt();
			
		int i = rows, j;
		
		while (i >= 1 ) 
		{
			j = 1 ; 
			while (j <= i ) 	
			{
				System.out.print(j+ " ");
				j++;
			}
			System.out.println();
			i--;
		}
		
		i = 2 ;
		while( i <= rows ) 
		{
			j = 1 ; 
			while (j <= i ) 	
			{
				System.out.print(j+ " ");
				j++;
			}
			System.out.println();
			i++;	

	}

	}
}
