import java.util.*;

class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;

        int min = nums[0], max = nums[0];
        for (int x : nums) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        if (min == max) return 0;              

        int size = Math.max(1, (int) Math.ceil((double) (max - min) / (n - 1)));
        int count = (max - min) / size + 1;

        int[] bMin = new int[count];
        int[] bMax = new int[count];
        Arrays.fill(bMin, Integer.MAX_VALUE);
        Arrays.fill(bMax, Integer.MIN_VALUE);

        for (int x : nums) {
            int idx = (x - min) / size;
            bMin[idx] = Math.min(bMin[idx], x);
            bMax[idx] = Math.max(bMax[idx], x);
        }

        int prev = min;
        int ans = 0;
        for (int i = 0; i < count; i++) {
            if (bMin[i] == Integer.MAX_VALUE) continue;   
            ans = Math.max(ans, bMin[i] - prev);          
            prev = bMax[i];
        }
        return ans;
    }
}