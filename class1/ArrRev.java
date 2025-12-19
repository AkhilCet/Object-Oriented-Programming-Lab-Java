import java.util.Scanner;

public class ArrRev{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int n;

		System.out.println("Enter how many numbers in array: ");
	
		n = sc.nextInt();

		int[] arr = new int[n];
		int[] revarr = new int[n];
		
		System.out.println("Enter array elements: ");

		for(int i=0;i<n;i++){
			arr[i] = sc.nextInt();
		}

		System.out.println("Array before: ");
		
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
		}

		for(int i=arr.length-1;i>=0;i--){
			revarr[i-(arr.length)] = arr[i];
		}
		
		System.out.println("Array after: ");
		
		for(int i=0;i<revarr.length;i++){
			System.out.println(revarr[i]);
		}
	}
}