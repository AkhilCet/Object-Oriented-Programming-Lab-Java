import java.util.Scanner;

public class Avg{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		float a;
		float b;
		float c;
		float sum;
		float avg;

		System.out.print("Enter three numbers: ");
	
		a = sc.nextFloat();
		b = sc.nextFloat();
		c = sc.nextFloat();

		sum = a+b+c;
		
		avg = sum/3;

		System.out.println("Average of given numbers is: "+avg);
	}
}