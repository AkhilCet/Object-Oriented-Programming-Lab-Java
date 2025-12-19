import java.util.Scanner;

public class SinCos{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		Float theta;

		System.out.print("Enter angle: ");
	
		theta = sc.nextFloat();

		double sin = Math.sin(theta*Math.PI/180);

		double cos = Math.cos(theta*Math.PI/180);

		System.out.println("Sine = " + sin +"\nCosine = " + cos);
	}

}