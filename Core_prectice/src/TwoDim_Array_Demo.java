import java.util.Scanner;

public class TwoDim_Array_Demo 
{
	public static int [] min_row(int[][] n)
	{	
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the size of array: ");
		int size=sc.nextInt(0);
		int [] result = new int[n.length];
		  int min=0;


		  for(int i=0;i<n.length;i++){


		       for(int j=0;j<n[0].length;j++){

		           if(n[i][j]<n[i][min]){
		               min=j;
		           }
		           result[i]=n[i][min];
		       } 


		  }

		  return result;
		  } 
	}


