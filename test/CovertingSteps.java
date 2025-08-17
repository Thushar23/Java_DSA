package test;

public class CovertingSteps {

	public static void main(String[] args) {
		 String s="thushar";
	        String s2= "shausn";
	        int cnt=0, maxi=0,ind=0,j=0;
	        String arr[]=new String[2];
	        if(s.length()>s2.length()) {
	        	arr[0]=s;
	        	arr[1]=s2;
	        }else {
	        	arr[0]=s2;
	        	arr[1]=s;
	        }
	            for(int i=0;i<arr[1].length();i++){
	                int k=i;
	                while(j<arr[0].length() && k<arr[1].length()){
	                    if(arr[1].charAt(k)==arr[0].charAt(j)){
	                        ind=j;
	                        j++;
	                        k++;
	                        cnt++;
	                        maxi=Math.max(cnt,maxi);
	                    }
	                    else if(j==arr[0].length()-1 && arr[1].charAt(k)!=arr[0].charAt(j)){
	                        j=ind+1;
	                        k++;
	                    }else{
	                        j++;
	                    }
	                }
	                
	            }
	            System.out.println(arr[0].length()-maxi);
	}

}
