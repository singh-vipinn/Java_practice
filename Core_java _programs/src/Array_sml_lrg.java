//Q.3 Write a program that asks the user to input ten integers and stores them in an array.The program should then find and print the smallest and largest values in the array.
import java.util.Scanner;
public class Array_sml_lrg
{												// TODO Auto-generated method stub
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int[] numbers=new int[10];								//Taking the 10 numbers of array
		for(int i=0;i<10;i++)
		{
			System.out.print("Enter integer "+(i+1)+": ");
			numbers[i]=sc.nextInt();
		}
		int min=numbers[0];
		int max=numbers[0];
		for(int i =1;i<numbers.length;i++)
		{
			if(numbers[i]<min)												//checking smallest number
			{
				min=numbers[i];												
			}
			if(numbers[i]>max)												//checking largest number
			{
				max=numbers[i];												//print largest and smallest values
			}
		}
		System.out.println("Smallest value: "+min);
		System.out.println("Largest value: "+max);
	}  
}  		
	   


	


