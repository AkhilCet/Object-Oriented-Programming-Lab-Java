import java.util.Scanner;

public class Sum{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int n;

		int sum = 0;

		System.out.print("Enter how many numbers: ");
	
		n = sc.nextInt();

		for(int i=1;i<=n;i++){
			sum = sum + i;
		}

		System.out.print("Sum of "+n+" numbers is: "+sum);
	}
}