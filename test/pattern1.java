package test;

public class pattern1 {

	public static void main(String[] args) {
		System.out.println();
		System.out.println();
		for(int i=0;i<5;i++)
		{ 
			for(int j=0;j<40;j++)
			{
				System.out.print(" ");
			}
			
			for(int j=0;j<5-i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		for(int i=0;i<5;i++)
		{ 
			for(int j=0;j<40-i;j++)
			{
				System.out.print(" ");
			}
			for(int j=0;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
