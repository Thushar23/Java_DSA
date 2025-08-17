package test;

import java.util.Scanner;

public class DiagnoalPrintMAtrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		int r = scan.nextInt();
		int c= scan.nextInt();
		int[][] arr = new int[r][c]; 
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr[i][j]=scan.nextInt();
			}
		}
		
		int cnt =0;
		for(int k=0;k<r+c-1;k++) {
			if(k>=r) {
				int i=r-1;
				int j=cnt+1;
				while(i>=cnt && j<c) {
					System.out.print(arr[i][j]+" ");
					i--;
					j++;
				}
				cnt++;
			}
			else {
				int i=k;
				int j=0;
				while(i>=0 && j<=k) {
					System.out.print(arr[i][j]+" ");
					i--;
					j++;
				}
			}
			System.out.println();
		}
	}

}
