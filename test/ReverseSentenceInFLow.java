package test;

import java.util.Stack;

public class ReverseSentenceInFLow {

	public static void main(String[] args) {
		String inp="I am Bad";
		String s="";
		String arr[]=inp.split(" ");
		Stack<String> stk = new Stack<>();
		for(String word:arr) {
			stk.push(word);
		}
		int x=0;
		while(!stk.isEmpty()) {
			int i=0;
			String wrd=stk.pop();
			while(x<inp.length() && i<wrd.length()) {
				if(inp.charAt(x)==' ') {
					s=s+" ";
					x++;
				}else {
					s=s+wrd.charAt(i);
					i++;
					x++;
				}
				
			}
		}
		System.out.println(s);
	}
	

}
