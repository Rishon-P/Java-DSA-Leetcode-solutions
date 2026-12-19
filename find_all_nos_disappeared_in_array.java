class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
                ArrayList<Integer> ans = new ArrayList<>();
                int n = nums.length;
                boolean[] present = new boolean[n+1];
                for (int i=0;i<n;i++){
                        present[nums[i]] = true;
                }
                for (int i=1;i<n+1;i++){
                        if (!present[i]){
                                ans.add(i);
                        }
                }
                return ans;
        }

}
