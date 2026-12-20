class Solution {
    public boolean canMakeSubsequence(String s, String t) {
                int m = s.length();
                int n = t.length();
                int covered = 0;
                int[] suffix = new int[n];
                int[] prefix = new int[n];
                if (m>n){
                        return false;
                }
                if (m==n){
                        boolean replaced = false;
                        for (int i=0;i<n;i++){
                            if (s.charAt(i)!=t.charAt(i)){
                                if (!replaced){
                                    replaced = true;
                                } else {
                                    return false;
                                }
                            }
                        }
                        return true;
                }
                for (int i=0;i<n;i++){
                        if (covered<m && t.charAt(i)==s.charAt(covered)){
                                covered++;
                        }
                        prefix[i] = covered;
                }
                covered = m-1;
                for (int i=n-1;i>-1;i--){
                        if (covered>-1 && t.charAt(i)==s.charAt(covered)){
                                covered--;
                        }
                        suffix[i] = m-1-covered;
                }
                for (int i=0;i<n;i++){
                        if (i==0){
                                if (suffix[i+1]>=m-1){
                                        return true;
                                }
                        } else if (i==n-1){
                                if (prefix[i-1]>=m-1){
                                        return true;
                                } else {
                                        return false;
                                }
                        } else {
                                if (prefix[i-1]+suffix[i+1]>=m-1){
                                        return true;
                                }
                        }
                }
                return false;

        }

}
