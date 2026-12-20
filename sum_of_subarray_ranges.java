class Solution {
    public long subArrayRanges(int[] nums) {
                long sum = 0;
                int n = nums.length;
                int max, min;   
                for (int i=0;i<n-1;i++){
                        min = Math.min(nums[i],nums[i+1]);
                        max = Math.max(nums[i],nums[i+1]);
                        sum += max-min;
                        for (int j=i+2;j<n;j++){
                                max = Math.max(max, nums[j]);
                                min = Math.min(min, nums[j]);
                                sum += max-min;
                        }
                }
                return sum;
        }

}
