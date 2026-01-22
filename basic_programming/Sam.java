import java.util.Scanner;
class Sam 
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the marks of maths");
		int maths = input.nextInt();
		System.out.println("Enter the marks of physics");
		int physics = input.nextInt();
		System.out.println("Enter the marks of chemistry");
		int chemistry = input.nextInt();
		int average = (maths+physics+chemistry)/3;
		System.out.println("Average marks= "+average);
	}
}