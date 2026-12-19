class Solution  {
  public int findMaxConsecutiveOnes(int[] nums) {
                int max = 0;
                int no_1 = 0;
                boolean is_one = false;
                int n = nums.length;
                for (int i=0;i<n;i++){
                        if (is_one){
                                if (nums[i]==1){
                                        no_1++;
                                } else {
                                        is_one = false;
                                        max = Math.max(max, no_1);
                                        no_1 = 0;
                                }
                        } else {
                                if (nums[i]==1){
                                        no_1++;
                                        is_one = true;
                                }      
                        }
                }
                return Math.max(max, no_1);
        }

}
