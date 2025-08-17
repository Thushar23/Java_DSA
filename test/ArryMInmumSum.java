package test;

import java.util.Arrays;

public class ArryMInmumSum {

	public static void main(String[] args) {
		int arr[]= {2,3,9,5,7,4};
		Arrays.sort(arr);
		int sum1=0;
		int sum2=0;
		for(int i=0;i<arr.length;i+=2) {
			sum1=sum1*10+arr[i];
			sum2=sum2*10+arr[i+1];
		}
		System.out.println(sum1+sum2);
		
	}

}
