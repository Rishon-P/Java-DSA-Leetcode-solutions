class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int[] largest_ind = largest_num(nums, -1, n);
        int[] largest_ind2 = largest_num(nums, largest_ind[1], n);

        long first2 = (long) largest_ind[0]*largest_ind2[0];
        return 100000*first2;



    }

    int[] largest_num(int[] nums, int invalid, int n){
        int largest = Integer.MIN_VALUE;
        int ind = -1;
        for (int i=0;i<n;i++){
            if (i!=invalid){
                if (Math.abs(nums[i])>largest){
                    largest = Math.abs(nums[i]);
                    ind = i;
                }
            }
        }
        return new int[]{largest, ind};
    }
}
