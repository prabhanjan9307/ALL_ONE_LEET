class Solution {
    public int maxLength(int[] nums) {
        int n = nums.length, best = 0;
        for (int i = 0; i < n; i++) {
            long p = 1, g = 0, l = 1;
            for (int j = i; j < n; j++) {
                p *= nums[j];
                if (p > 25200) break; 
                g = gcd(g, nums[j]);
                l = l / gcd(l, nums[j]) * nums[j];
                if (p == g * l) best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}