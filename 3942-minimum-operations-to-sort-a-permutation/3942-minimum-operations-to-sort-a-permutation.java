class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        boolean sorted = true;
        for (int i = 0; i < n; i++) {
            if (nums[i] != i) { sorted = false; break; }
        }
        if (sorted) return 0;

        int k = nums[0];
        boolean asc = true;
        for (int i = 0; i < n; i++) {
            if (nums[i] != (k + i) % n) { asc = false; break; }
        }
        if (asc) return Math.min(n - k, k + 2);
        int d = nums[0];
        boolean desc = true;
        for (int i = 0; i < n; i++) {
            if (nums[i] != ((d - i) % n + n) % n) { desc = false; break; }
        }
        if (desc) {
            int kp = (d + 1) % n;
            return Math.min(kp + 1, n - kp + 1);
        }

        return -1;
    }
}