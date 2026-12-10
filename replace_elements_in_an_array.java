class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
                int[] arr = new int[1000001];
                int n = nums.length;
                int m = operations.length;
                for (int i=0;i<n;i++){
                        arr[nums[i]] = i;
                }
                for (int i=0;i<m;i++){
                        int ind = arr[operations[i][0]];
                        nums[ind] = operations[i][1];
                        arr[operations[i][1]] = ind;
                }
                return nums;
        }

}
