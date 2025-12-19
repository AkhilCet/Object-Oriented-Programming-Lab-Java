import java.util.Scanner;

public class Largest3{
	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		float a;
		float b;
		float c;

		System.out.print("Enter three numbers: ");
	
		a = sc.nextFloat();
		b = sc.nextFloat();
		c = sc.nextFloat();

		if(a>b && a>c)
		{
			System.out.println("Largest of given numbers is: "+a);
		}

		else if(b>a && b>c)
		{
			System.out.println("Largest of given numbers is: "+b);
		}

		else if(c>b && c>a)
		{
			System.out.println("Largest of given numbers is: "+c);
		}
		
		else{
			System.out.println("All of given numbers are equal");
		}

	}
}