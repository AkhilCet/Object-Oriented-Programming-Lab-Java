import java.util.Scanner;

public class TargetSum{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		int n;

		int target;

		System.out.println("Enter how many numbers in array: ");
	
		n = sc.nextInt();

		int[] arr = new int[n];
		
		System.out.println("Enter array elements: ");

		for(int i=0;i<n;i++){
			arr[i] = sc.nextInt();
		}


		System.out.print("Enter target sum: ");
	
		target = sc.nextInt();

		for(int i=0;i<arr.length-1;i++){
			for(int j=i+1;j<arr.length;j++){
				if((arr[i]+arr[j]) == target){
					System.out.println("indicies: "+i+","+j);
				}
			}
		}

	}
}