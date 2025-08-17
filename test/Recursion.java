package test;

public class Recursion {
	public static void sequences(String str,int idx,String newString) {
		if(idx==str.length()) {
			System.out.println(newString);
			return;
		}
		char currChar = str.charAt(idx);
		
		//char to be added
		sequences(str,idx+1,newString+currChar);
		
		//char not to be added
		sequences(str,idx+1,newString);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "aabbcde ";
		sequences(str,0,"");
	}

}
