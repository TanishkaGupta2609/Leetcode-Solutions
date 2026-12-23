class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long totalAppeal = 0;
        long currentEndingAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            // Substrings ending at i that contain s[i] start in (lastSeen[c] + 1 .. i].
            currentEndingAppeal += i - lastSeen[c];
            totalAppeal += currentEndingAppeal;
            lastSeen[c] = i;
        }

        return totalAppeal;
    }
}