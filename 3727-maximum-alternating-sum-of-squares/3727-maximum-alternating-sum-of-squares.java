import java.util.Arrays;

class Solution {
    public long maxAlternatingSum(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            nums[i] = Math.abs(nums[i]);
        }

        Arrays.sort(nums);

        int m = nums.length / 2;
        long d = 0;
        long e = 0;

        for (int i = 0; i < m; i++) {
            d += (long) nums[i] * nums[i];
        }

        for (int i = m; i < nums.length; i++) {
            e += (long) nums[i] * nums[i];
        }

        return e - d;
    }
}