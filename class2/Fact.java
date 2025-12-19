import java.util.Scanner;

public class Fact{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int n;

		System.out.print("Enter n: ");
	
		n = sc.nextInt();

		int fact = Factorial(n);

		System.out.println(fact);

	}

	public static int Factorial(int num)
	{
		if(num<=1)
		{
			return 1;
		}

		else
		{
			return num * Factorial(num-1);
		}
	}

}