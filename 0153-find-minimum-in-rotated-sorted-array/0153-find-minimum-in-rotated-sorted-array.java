class Solution {
    public int findMin(int[] nums) {
        int a=Integer.MAX_VALUE;
        int b=Integer.MAX_VALUE;
        for(int i=0;i<nums.length/2;i++)
        {
            if(nums[i]<a)
            {
                a=nums[i];
            }
        }
        for(int i=nums.length/2;i<nums.length;i++)
        {
            if(nums[i]<b)
            {
                b=nums[i];
            }
        }
        return Math.min(a,b);
    }
}