import java.until.Scanner;
class convert2
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		system.out.println("Enter the distance in feet:");
		int f = input.nextInt();
		double d = f/3;
		System.out.println("Height in yard:"+d);
		double a = d/1760;
		system.out.println("Height in miles:"+a);
	}
}