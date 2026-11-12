import java.util.*;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> lr = new ArrayList<>();
        Arrays.sort(nums);                                
        int n = nums.length;

        for (int j = 0; j < n - 3; j++) {
            if (j > 0 && nums[j] == nums[j - 1]) continue;

            for (int i = j + 1; i < n - 2; i++) {    
                if (i > j + 1 && nums[i] == nums[i - 1]) continue;

                int l = i + 1;
                int r = n - 1;
                while (l < r) {
                    long sum = (long) nums[j] + nums[i] + nums[l] + nums[r];  
                    if (sum == target) {
                        lr.add(Arrays.asList(nums[j], nums[i], nums[l], nums[r]));
                        l++;
                        r--;
                        while (l < r && nums[l] == nums[l - 1]) l++;
                        while (l < r && nums[r] == nums[r + 1]) r--;
                    } else if (sum < target) {
                        l++;
                    } else {
                        r--;
                    }
                }
            }
        }
        return lr;
    }
}