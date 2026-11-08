class Solution {
    public int singleNonDuplicate(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (i + 1 < nums.length && nums[i] == nums[i + 1]) {
                i++; 
            } else {
                return nums[i];
            }
        }
        return 0;
    }
}