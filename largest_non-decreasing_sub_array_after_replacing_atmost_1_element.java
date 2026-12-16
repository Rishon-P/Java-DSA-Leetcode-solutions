class Solution {
    public int longestSubarray(int[] nums) {
        int maxl = 0;
        int m = nums.length;
        int[] prefix = new int[m];
        int[] suffix = new int[m];
        for (int i=0;i<m;i++){
            int pc = 0;
            int poc = 0;
            int pres_suf = 0;
            if (i==0 || suffix[i-1]-1==0){
                if (i!=m-1){
                    suffix[i] = 1;
                    for (int j=i+2;j<m;j++){
                        if (nums[j]>=nums[j-1]){
                            suffix[i]++;
                        } else {
                            break;
                        }
                    }
                } else {
                    suffix[i] = 0;
                }
            } else {
                suffix[i] = suffix[i-1]-1;
            }
            if (i!=0){
                if (i==1){
                    prefix[i]++;
                } else {
                    if (nums[i-1]>=nums[i-2]){
                        prefix[i] = prefix[i-1]+1;
                    } else {
                        prefix[i] = 1;
                    }
                }
            } 
            if (i==0){
                maxl = suffix[i]+1;
            } else {
                if (i!=m-1 && nums[i-1]<=nums[i+1]){
                    maxl = Math.max(maxl, prefix[i]+suffix[i]+1);
                } else {
                    maxl = Math.max(maxl, Math.max(prefix[i], suffix[i])+1);
                }
            }
            
        }
        return maxl;
        
        
    }
}
