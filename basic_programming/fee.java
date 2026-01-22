import java.util.Scanner;
class fee
{
	public static void main(Sttring args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the fee of college:");
		int f = input.nextInt();
		int d = (f*10)/100;
		System.out.println("Discounted price is:"+d);
		int a = f-d;
		System.out.printnln("fee to be paid:"+a);
	}
}