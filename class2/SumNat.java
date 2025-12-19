import java.util.Scanner;

public class SumNat{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int a;

		System.out.print("Enter a number: ");
		a = sc.nextInt();

		int sum = NumberSum(a);

		System.out.println(sum);

	}

	public static int NumberSum(int num)
	{
		int sum = 0;

		for(int i=1;i<=num;i++)
		{
			sum+=num;
		}

		return sum;

	}

}