package test;

public class ListIterator {

	public static void recursion(int num,int val) {
		int n=num;
		int div=val;
		while(n>1) {
			if(n%div==0) {
				System.out.print(div+" ");
				n=n/div;
			}else {
				div++;
			}
		}
	}
	public static void main(String[] args) {
		int n=12;
		int div=2;
		recursion(n,div);
	}

}
