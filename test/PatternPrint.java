package test;

public class PatternPrint {

	public static void main(String[] args) {
		int evennum=0;
		int oddnum=1;
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(j%2==0 && i%2!=0 || j%2!=0 && i%2==0 ) {
					if(j%2==0) {
						System.out.print(oddnum);
						oddnum+=2;
					}
					else {
						evennum+=2;
						System.out.print(evennum);
					}
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

}
