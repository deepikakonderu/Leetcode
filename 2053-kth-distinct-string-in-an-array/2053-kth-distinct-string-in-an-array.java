import java.util.HashSet;
import java.util.Set;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> distinct = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String s : arr) {
            if (duplicates.contains(s)) {
                continue;
            }
            if (!distinct.add(s)) {
                // Already seen once -> move to duplicates
                distinct.remove(s);
                duplicates.add(s);
            }
        }

        int count = 0;
        for (String s : arr) {
            if (distinct.contains(s)) {
                count++;
                if (count == k) {
                    return s;
                }
            }
        }
        return "";
    }
}