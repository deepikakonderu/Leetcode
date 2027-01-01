public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            // Avoids (left + right) / 2 integer overflow
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid)) {
                right = mid; // mid could be the first bad version
            } else {
                left = mid + 1; // first bad version is strictly after mid
            }
        }

        return left;
    }
}