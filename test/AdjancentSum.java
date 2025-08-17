package test;

public class AdjancentSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,3,5,7,8,6,4};
		int sum1=0;
		int sum2=0;
		int n;
		if(arr.length%2==0) {
			n=arr.length-1;
		}
		else {
			n=arr.length;
		}
		for(int i=0;i<n;i+=2) {
			sum1+=arr[i];
			if(i<arr.length) {
				sum2+=arr[i+1];
			}
		}
		System.out.println(Math.max(sum1, sum2));
	}

}
