class Solution {
    private Boolean[][][] memo;
    private int n, m;
    private String s1, s2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.memo = new Boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        int offset = diff + 1000;
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean res = false;

        // If s1 is ahead, advance s2
        if (i < n && j < m && diff == 0) {
            if (Character.isDigit(s1.charAt(i))) {
                res = tryDigits(s1, i, j, diff, true);
            } else if (Character.isDigit(s2.charAt(j))) {
                res = tryDigits(s2, j, i, diff, false);
            } else if (s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0 && j < m) {
            if (Character.isDigit(s2.charAt(j))) {
                res = tryDigits(s2, j, i, diff, false);
            } else {
                res = dfs(i, j + 1, diff - 1);
            }
        } else if (diff < 0 && i < n) {
            if (Character.isDigit(s1.charAt(i))) {
                res = tryDigits(s1, i, j, diff, true);
            } else {
                res = dfs(i + 1, j, diff + 1);
            }
        } else if (i < n && diff == 0 && Character.isDigit(s1.charAt(i))) {
            // Handle edge case if j == m
            res = tryDigits(s1, i, j, diff, true);
        } else if (j < m && diff == 0 && Character.isDigit(s2.charAt(j))) {
            // Handle edge case if i == n
            res = tryDigits(s2, j, i, diff, false);
        }

        return memo[i][j][offset] = res;
    }

    private boolean tryDigits(String s, int start, int otherIdx, int diff, boolean isS1) {
        int val = 0;
        for (int k = start; k < s.length() && Character.isDigit(s.charAt(k)); k++) {
            val = val * 10 + (s.charAt(k) - '0');
            if (isS1) {
                if (dfs(k + 1, otherIdx, diff + val)) return true;
            } else {
                if (dfs(otherIdx, k + 1, diff - val)) return true;
            }
        }
        return false;
    }
}