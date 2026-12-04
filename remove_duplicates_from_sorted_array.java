class Solution {
    public int removeDuplicates(int[] nums) {
        int prev = -101;
        int i = 0;
        for (int num:nums){
            if (num!=prev){
                nums[i] = num;
                prev = num;
                i++;
            }
        }
        return i;
    }
}
