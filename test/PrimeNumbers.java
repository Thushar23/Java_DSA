package test;

import java.util.*;

public class PrimeNumbers {
	public static void main(String[] args) {
		int arr[]= {43,6,23,76,98,98,13,65,88,88,71};
		
		int max = 0;
		int max2=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<max && arr[i]>max2) {
				max2=arr[i];
			}
		}
		System.out.println(max2);
	}	

}
