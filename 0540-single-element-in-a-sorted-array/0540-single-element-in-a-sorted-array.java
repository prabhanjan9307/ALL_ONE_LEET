class Solution {
    public int singleNonDuplicate(int[] nums) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (mid % 2 == 0) {
                if (mid < nums.length - 1  && nums[mid] == nums[mid + 1]) {
                    l = mid + 1;
                } else r = mid;
            } else {
                if (mid > 0 && nums[mid] == nums[mid - 1]) {
                    l = mid + 1;
                } else r = mid;
            }
        }
        return nums[l];
    }
}