package test;

import java.util.Arrays;
import java.util.Scanner;

public class ClaimbingStairs {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("R:");
		int r = scan.nextInt();
		System.out.println("C:");
		int c = scan.nextInt();
		int[][] arr=new int[r][c];
		int[] arr1=new int[r*c];
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=scan.nextInt();
			}
		}
		for(int i=0;i<r-1;i++) {
			for(int j=0;j<c;j++) {
				if(i==0 && j==c-1) {
					System.out.print(arr[i][j]+",");
					System.out.print(arr[i+1][j]+",");
					for(int k=c-1;k>=0;k--) {
						System.out.print(arr[i+2][k]+",");
					}
					continue;
				}		
				if(i==1 && j==c-2) {
					System.out.print(arr[i][j]);
					break;
				}
				System.out.print(arr[i][j]+",");
			}
		}

	}
	

}
