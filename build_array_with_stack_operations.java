class Solution {
    public List<String> buildArray(int[] target, int n) {
                ArrayList<String> ans = new ArrayList<>();
                int len = target.length;
                int j = 1, top = 0;
                int to_remove = 0;
                int[] formed = new int[len];
                for (int num:target){
                        for (int i=j;i<num;i++){
                                ans.add("Push");
                                top++;
                                to_remove++;
                                j++;
                        }
                        for (int i=0;i<to_remove;i++){
                                ans.add("Pop");
                                top--;
                        }
                        ans.add("Push");
                        top++;
                        to_remove = 0;
                        j++;
                }
                return ans;
        }

}
