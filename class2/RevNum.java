import java.util.Scanner;

public class RevNum{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int a;
		int rev=0;

		System.out.print("Enter a number: ");
		a = sc.nextInt();

		while(a>0)
		{
			rev = rev*10+a%10;
			a=a/10;
		}

		System.out.println(rev);
	}
}