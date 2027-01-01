/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int binarySearch(int l, int h){
        int firstVersion = -1;
        while(l<=h){
            int m = l+(h-l)/2;
            boolean isBad = isBadVersion(m);
            if(isBad){
                h = m-1;
                firstVersion = m;
            }else{
                l = m+1;
            }
        }
        
        return firstVersion;
        
    }
    public int firstBadVersion(int n) {
        return binarySearch(1,n);
    }
}