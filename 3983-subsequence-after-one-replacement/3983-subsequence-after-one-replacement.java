class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        // pref[i]: earliest index in t where s[i] can be matched from left to right
        int[] pref = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            pref[i] = j;
            if (j < m) {
                j++;
            }
        }
        
        // Already a subsequence with 0 replacements
        if (pref[n - 1] < m) {
            return true;
        }
        
        // suff[i]: latest index in t where s[i] can be matched from right to left
        int[] suff = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            suff[i] = j;
            if (j >= 0) {
                j--;
            }
        }
        
        // Try replacing s[i] for every index i
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];
            
            // Check if prefix and suffix both matched and leave at least 1 character between them
            if (left < m && right >= 0 && left + 1 < right) {
                return true;
            }
        }
        
        return false;
    }
}