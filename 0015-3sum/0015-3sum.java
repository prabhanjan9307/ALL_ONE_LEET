class Solution {
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> so=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            if(i>0&&nums[i]==nums[i-1])
                continue;
            int left=i+1;
            int right=nums.length-1;
            while(left<right)
            {
                int s=nums[i]+nums[left]+nums[right];
                if(s==0)
                {
                    so.add(Arrays.asList(nums[i],nums[left],nums[right]));
                while(left<right&&nums[left]==nums[left+1])
                {
                    left++;
                }
                while(left<right&&nums[right]==nums[right-1])
                {
                    right--;
                }
                left++;
                right--;
            }
                else if(s<0)
                    left++;
                else
                    right--;
            }
        }
        return so;
    }
    public static void main(String args[])
    {
        int arr[]={-1,0,1,2,-1,-4};
        System.out.print(threeSum(arr));
    }
}