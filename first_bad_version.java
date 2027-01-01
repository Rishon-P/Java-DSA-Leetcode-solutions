public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int start = 1;
        int end = n;
        int mid = 0;
        if (n==1){
            return 1;
        }
        while (start<=end){
            mid = start + (end-start)/2;
            if (isBadVersion(mid)){
                if (mid!=1){
                    if (!isBadVersion(mid-1)){
                        return mid;
                    } else {
                        end = mid-1;
                    }
                } else {
                    return mid;
                }
            } else {
                start = mid + 1;
            }
        }
        return mid;
    }
}
