package test;

public class FormulaWords {

	public static void main(String[] args) {
		String str="abbccccdz";
		String str1="";
		int cnt=1;
		for(int i=0;i<str.length()-1;i++) {
			if(str.charAt(i)==str.charAt(i+1)) {
				if(i==str.length()-2) {
					if(str.charAt(i)==str.charAt(i+1)) {
						cnt+=1;
						str1=str1+str.charAt(i)+cnt;
					}
				}else {
					cnt++;
				}
				
			}else {
				if(i==str.length()-2) {
					if(str.charAt(i)!=str.charAt(i+1)) {
						str1=str1+str.charAt(i)+str.charAt(i+1);
					}
				}
					else if(cnt>1) {
					str1=str1+str.charAt(i)+cnt;
					cnt=1;
				}else 
				{
					str1=str1+str.charAt(i);
				}
				
			}
		}
		System.out.println(str1);

	}

}

