import java.util.Scanner;

public class RightTriangle2{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int n;

		System.out.print("Enter n: ");
	
		n = sc.nextInt();

		int x = 1+(n-1)*2;

		for(int i=0;i<n;i++)
		{
			for(int j=0;j<x;j++)
			{
				System.out.print("*");
			}
			System.out.print("\n");
			x=x-2;
		}

	}
}