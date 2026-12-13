class Solution {
	public String replaceDigits(String s) {
		int n = s.length();
        	StringBuilder ans = new StringBuilder("");
        	for (int i=0;i<n;i+=2){
            		ans.append(s.charAt(i));
            		if (i==n-1){
                		break;
            		}
			char ch = (char)char ch = (char)((int)s.charAt(i) + s.charAt(i+1)-'0');
            		ans.append(ch); 
        	}
        	return ans.toString();
    	}
	
	public static void main(String[] args){
		Solution sol = new Solution();
		String s = "a1c1e1";
		sol.replaceDigits(s);
	}	
}
