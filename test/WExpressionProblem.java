package test;

import java.util.Stack;

public class WExpressionProblem {

	public static void main(String[] args) {
		String exp="[(a+b)*(c-d)+{(e-f)+(g/h)}]";
		Stack<Character> stc = new Stack<>();
		boolean flag=true;
		for(int i=0;i<exp.length();i++) {
			if(exp.charAt(i)=='{') {
				stc.push(exp.charAt(i));
			}
			else if(exp.charAt(i)=='}') {
				int var = stc.pop();
				if(var!='{') {
					flag=false;
				}
			}
			else if(exp.charAt(i)=='[') {
				stc.push(exp.charAt(i));
			}
			else if(exp.charAt(i)==']') {
				int var = stc.pop();
				if(var!='[') {
					flag=false;
				}
			}
			else if(exp.charAt(i)=='(') {
				stc.push(exp.charAt(i));
			}
			else if(exp.charAt(i)==')') {
				int var = stc.pop();
				if(var!='(') {
					flag=false;
				}
			}
			
		}
		System.out.println(flag);
		

	}

}
