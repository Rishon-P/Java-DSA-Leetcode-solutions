class Solution {
    public int removeElement(int[] nums, int val) {
        int siz = nums.length ;
        int replace = siz - 1;
        for (int i=0;i<siz;i++){
            if (nums[i]==-1){
                break;
            }
            while (nums[replace]==val){
                nums[replace] = -1;
                replace--;
                if (replace==-1){
                    return 0;
                }
            }
            if (nums[i]==val){
                if (replace!=i){
                    nums[i] = nums[replace];
                    nums[replace] = -1;
                    replace--;
                } else {
                    nums[i] = -1;
                    replace--;
                }
            }
        }
        return replace+1;
    }
}
