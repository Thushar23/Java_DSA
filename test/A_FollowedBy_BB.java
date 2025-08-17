package test;

public class A_FollowedBy_BB {
	public static void main(String[] args) {
		String str="ab";
		boolean flag=true;
		int cnt=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='b') {
				if(i==str.length()-1) {
					cnt++;
					if(cnt==1||cnt>2) flag=false;
				}else {
					cnt++;
				}
			}else {
				if(cnt==1||cnt>2) {
					flag=false;
				}else {
					cnt=0;
			}	
		}
	}
		if(flag) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
		}
	}
}

