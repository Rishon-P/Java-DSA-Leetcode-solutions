class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] sum = new long[n];
        int[] avg = new int[n];
        sum[0] = nums[0];
        avg[0] = nums[0];
        for (int i=1;i<n;i++){
            sum[i] = sum[i-1] + nums[i];
            avg[i] = (int)(sum[i]/(i+1));
        }
        long total = sum[n-1];
        int min = Integer.MAX_VALUE;    
        int minInd = 0;
        for (int i=0;i<n-1;i++){
            avg[i] = (int)Math.abs(avg[i] - ((total-sum[i])/(n-i-1)));
            if (avg[i]<min){
                min = avg[i];
                minInd = i;
            }
        }
        
        
        if (min>avg[n-1]){
            return n-1;
        }
        return minInd;
    
    }
}
