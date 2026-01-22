import java.util.Scanner;
class Harry
{
	public static void main(String args[])
	{
		Scanner input= new Scanner(System.in);
		System.out.println("Enter your birth year");
		int birth_year=input.nextInt();
		System.out.println("Enter current year");
		int current_year=input.nextInt();
		int age=current_year-birth_year;
        System.out.println("äge of harry= "+age);
    }
}
