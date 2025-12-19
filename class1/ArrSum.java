import java.util.Scanner;

public class ArrSum{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int n;

		int sum = 0;

		int[] arr = new int[n];

		System.out.print("Enter how many numbers: ");
	
		n = sc.nextInt();



		for(int i=0;i<n;i++){
			arr[i] = sc.nextInt();
		}

		for(int i=0;i<arr.length;i++){
			sum += arr[i];
		}


		System.out.println("Sum of numbers in array is: "+sum);
	}
}