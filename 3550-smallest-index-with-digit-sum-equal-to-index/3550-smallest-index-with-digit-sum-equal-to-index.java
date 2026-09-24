class Solution {
    public int smallestIndex(int[] nums) {
        int largest=Integer.MAX_VALUE;
        int c;
        int m=0;
        for(int i=0;i<nums.length;i++)
        {
            m=0;
            for(int j=nums[i];j>0;j=j/10)
            {
                c=j%10;
                m+=c;
            }
            if(m==i)
            {
                return i;
            }
        }
        return -1;
    }
}