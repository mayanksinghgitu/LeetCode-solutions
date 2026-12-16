class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) left[i] = left[i - 1] + 1;
        }
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) right[i] = right[i + 1] + 1;
        }
        int maxLen = Math.max(right[1] + 1, left[n - 2] + 1);
        for (int i = 1; i < n - 1; i++) {
            int len = (nums[i - 1] <= nums[i + 1])
                ? left[i - 1] + 1 + right[i + 1]
                : Math.max(left[i - 1], right[i + 1]) + 1;
            maxLen = Math.max(maxLen, len);
        }

        return maxLen;
    }
}