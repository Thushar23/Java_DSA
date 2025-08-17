package test;

import java.util.Arrays;

public class TripletExists {

	public static void main(String[] args) {
		int arr[]= {2,4,1,0,7,8,5,6,3,9};
		int target=10;
		Arrays.sort(arr);
		int l=0;
		int r=0;
		boolean flag=false;
		for(int i=0;i<arr.length;i++) {
			l=i+1;
			r=arr.length-1;
			while(r>l) {
				int sum=arr[i]+arr[l]+arr[r];
				if(target==sum) {
					flag=true;
					System.out.print("{"+arr[i]+","+arr[l]+","+arr[r]+"} ");
					break;
				}
				else if(sum>target) {
					r--;
				}else {
					l++;
				}
			}
		}
		
		if(flag) {
			System.out.println("Exists");
		}else {
			System.out.println("Not Exists");
		}
	}

}
