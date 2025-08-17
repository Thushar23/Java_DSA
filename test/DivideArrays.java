package test;

public class DivideArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4,5,5,10};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		int maxi=sum/2;
		int sum2=0;
		int i=0;
		while(sum2!=maxi) {
			sum2+=arr[i];
			System.out.print(arr[i]+" ");
			i++;
		}
		System.out.println();
		
		for(int k=i;k<arr.length;k++) {
			System.out.print(arr[k]+" ");
		}
		
	}

}
