class Solution {
    public int[] findErrorNums(int[] nums) {
                int n = nums.length;
                int[] present = new int[n+1];
                int miss = 0;
                int repeat = 0;
                for (int i=0;i<n;i++){
                        if (present[nums[i]]==0){
                                present[nums[i]] = 1;
                        } else {
                                repeat = nums[i];
                        }
                }
                for (int i=1;i<n+1;i++){
                        if (present[i]==0){
                                miss = i;
                        }
                }
                return new int[]{repeat, miss};
        }

}
