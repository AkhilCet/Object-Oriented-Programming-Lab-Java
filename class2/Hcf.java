import java.util.Scanner;

public class Hcf{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int a,b;

		System.out.print("Enter a: ");
		a = sc.nextInt();

		System.out.print("Enter b: ");
		b = sc.nextInt();

		int hcf = 1;
		int lar = (a>b)?a:b;

		for(int i=1;i<=lar;i++)
		{
			if(a%i==0 && b%i==0)
			{
				hcf = i;
			}
		}

		System.out.println(hcf);
	}
}