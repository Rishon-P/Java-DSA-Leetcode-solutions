class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
                int  n = nums.length;
                int[] count_nos = new int[101];
                for (int i=0;i<n;i++){
                        count_nos[nums[i]]++;
                }
                int[] ans = new int[n];
                for (int i=0;i<n;i++){
                        for (int j=0;j<nums[i];j++){
                                ans[i] += count_nos[j];
                        }
                }
                return ans;
        }

}
