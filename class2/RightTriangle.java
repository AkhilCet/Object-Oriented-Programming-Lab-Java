import java.util.Scanner;

public class RightTriangle{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int n;
		int x = 1;

		System.out.print("Enter n: ");
	
		n = sc.nextInt();

		for(int i=0;i<n;i++)
		{
			for(int j=0;j<x;j++)
			{
				System.out.print("*");
			}
			System.out.print("\n");
			x=x+2;
		}

	}
}