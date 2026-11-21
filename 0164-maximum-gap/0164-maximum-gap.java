import java.util.*;
class Solution {
    public int maximumGap(int[] nums) {
        if(nums.length<2)return 0;
       Arrays.sort(nums);
       int left=0;
       int max=Integer.MIN_VALUE;
       for(int i=1;i<nums.length;i++)
       {
            max=Math.max(Math.abs(nums[left]-nums[i]),max);
            left++;
       } 
       return max;
    }
}