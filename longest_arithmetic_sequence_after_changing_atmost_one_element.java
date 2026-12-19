class Solution {
    public int longestArithmetic(int[] nums) {
                int n = nums.length;
                int[] L = new int[n];
                int[] R = new int[n];
                L[0] = 0;
                L[1] = 2;
                R[n-1] = 0;
                R[n-2] = 2;
                int dif = nums[1] - nums[0];
                int dif_s = nums[n-1] - nums[n-2];
                for (int i=2;i<n;i++){
                        if (dif == nums[i] - nums[i-1]){
                                L[i] = L[i-1] + 1;
                        } else {
                                dif = nums[i] - nums[i-1];
                                L[i] = 2;
                        }
                }
                for (int i=n-3;i>-1;i--){
                        if (dif_s == nums[i+1]-nums[i]){
                                R[i] = R[i+1] + 1;
                        } else {
                                dif_s = nums[i+1] - nums[i];
                                R[i] = 2;
                        }
                }
                int max = R[1] + 1;
                for (int i=1;i<n;i++){
                        if (i==1){
                                if ((double)nums[i+2]-nums[i+1]==((double)nums[i+1]-nums[i-1])/2){
                                        max = Math.max(R[i+1]+2, max);
                                }else {
                                        max = Math.max(R[i+1]+1, max);
                                }
                        } else if (i >= n-2){
                                if (i==n-2){
                                        if ((double)nums[i-1]-nums[i-2]==((double)nums[i+1]-nums[i-1])/2){
                                                max = Math.max(L[i-1]+2, max);
                                        } else {
                                                max = Math.max(L[i-1]+1, max);
                                        }
                                } else {
                                        max = Math.max(L[i-1]+1, max);
                                }
                        } else {
                                if (nums[i+2]-nums[i+1]==nums[i-1]-nums[i-2] && ((double)nums[i+1]-nums[i-1])/2==(double)nums[i+2]-nums[i+1]){
                                        max = Math.max(max, L[i-1]+R[i+1]+1);
                                } else {
                                        if (R[i+1]>L[i-1]){
                                                if ((double)nums[i+2]-nums[i+1]==((double)nums[i+1]-nums[i-1])/2){
                                                        max = Math.max(max, R[i+1]+2);
                                                } else {
                                                        max = Math.max(max, R[i+1]+1);
                                                }
                                        } else if (R[i+1]<L[i-1]) {
                                                if ((double)nums[i-1]-nums[i-2]==((double)nums[i+1]-nums[i-1])/2){
                                                        max = Math.max(max, L[i-1]+2);
                                                } else {
                                                        max = Math.max(max, L[i-1]+1);
                                                }
                                        } else {
                                                if ((double)nums[i+2]-nums[i+1]==((double)nums[i+1]-nums[i-1])/2){
                                                        max = Math.max(max, 4);
                                                } else if (nums[i-1]-nums[i-2]==(nums[i+1]-nums[i-1])/2){
                                                        max = Math.max(max, 4);
                                                } else {
                                                        max = Math.max(max, L[i-1]+1);
                                                }
                                        }
                                }
                        }
                }
                return max;
        }





}
