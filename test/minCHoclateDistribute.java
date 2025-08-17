package test;

public class minCHoclateDistribute {

	public static void main(String[] args) {
		int arr[]= {1,2,3,3,5};
		int cnt=1;
		int sum=1;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>arr[i-1]) {
				cnt++;
				sum+=cnt;
			}else if(arr[i]==arr[i-1]) {
				cnt=1;
				sum+=cnt;
			}
		}
		System.out.println(sum);
	}

}
