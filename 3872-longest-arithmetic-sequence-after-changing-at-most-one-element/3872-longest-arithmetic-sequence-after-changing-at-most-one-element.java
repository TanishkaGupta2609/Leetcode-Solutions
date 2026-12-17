class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        // left[i]: longest arithmetic subarray ending at index i
        left[0] = 1;
        left[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        // right[i]: longest arithmetic subarray starting at index i
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Try replacing each element nums[i]
        for (int i = 0; i < n; i++) {
            // 1. Extend only the left subarray
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // 2. Extend only the right subarray
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // 3. Bridge left and right subarrays if the difference is even
            if (i > 0 && i < n - 1 && (nums[i + 1] - nums[i - 1]) % 2 == 0) {
                int d = (nums[i + 1] - nums[i - 1]) / 2;
                int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                int rightLen = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}