package test;

import java.util.*;

public class FileReader {

	public static void main(String[] args) {
		String s="aabb ccdd xyz";
		String[] words=s.split(" "); 
		int maxi=-1;
		int maxwrd=-1;
		boolean flag=false;
		String str="";
		for(String word:words) {
			int wrdcnt=0;
			for(int i=0;i<word.length();i++) {
				int cnt = 0;
				for(int j=0;j<word.length();j++) {
					if(word.charAt(i)==word.charAt(j)) {
						cnt++;
						maxi=Math.max(maxi,cnt);
					}
				
					if(cnt>1) {
						flag=true;
						wrdcnt++;
					}
				}
			}
			if(wrdcnt>maxwrd) {
				maxwrd=wrdcnt;
				str=word;
			}else if(wrdcnt==maxwrd) {
				str=str+" "+word;
			}
		}
			if(flag) {
				System.out.println(str);
			}else {
				System.out.println(-1);
			}
	}

}
