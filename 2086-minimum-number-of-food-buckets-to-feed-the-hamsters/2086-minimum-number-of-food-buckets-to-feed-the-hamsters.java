class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Greedy choice: place a bucket on the right (i + 1) if possible,
                // because it can also feed a potential hamster at i + 2.
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip i + 1 (bucket) and i + 2 (already fed by this bucket)
                } 
                // 2. Otherwise, we must place a bucket on the left (i - 1) if empty.
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. No empty space on either side -> impossible to feed this hamster.
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}