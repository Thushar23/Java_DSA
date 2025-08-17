package test;

public class StringCHecker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="i am in nitte colleger";
		
		String newS1="";
		for(int i=0;i<s1.length();i++) {
			if(s1.charAt(i)==' ') {
				newS1=newS1+" ";
			}
			if(s1.charAt(i)!='a' && s1.charAt(i)!='e' && s1.charAt(i)!='i' &&  s1.charAt(i)!='o' && s1.charAt(i)!='u') {
				newS1=newS1+s1.charAt(i);
			}
		}
		System.out.print(newS1);
		
		
	}

}
