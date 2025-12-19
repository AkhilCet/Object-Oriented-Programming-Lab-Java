import java.util.Scanner;

public class FindNum{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int n;

		int x;

		System.out.println("Enter how many numbers in array: ");
	
		n = sc.nextInt();

		int[] arr = new int[n];
		
		System.out.println("Enter array elements: ");

		for(int i=0;i<n;i++){
			arr[i] = sc.nextInt();
		}


		System.out.print("Enter number to be searched: ");
	
		x = sc.nextInt();

		for(int i=0;i<arr.length;i++){
			if(x==arr[i])
			{
				System.out.println("Element found at position "+i);
			}
		}

	}
}