import java.util.Scanner;

public class calculator
{
	public static void main(String args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter 2 numbers : ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		System.out.println("Addition = " + (a + b));
		System.out.println("Subtraction = " + (a - b));
		System.out.println("Multiplication = " + (a * b));
		
		sc.close();
	}
}
