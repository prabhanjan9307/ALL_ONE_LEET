class Solution {
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> so=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-3;i++)
        {
            if(i>0&&nums[i]==nums[i-1])
            {
                continue;
            }
            for(int j=i+1;j<nums.length-2;j++)
            {
                if(j>i+1&&nums[j]==nums[j-1])
                {
                    continue;
                }
                int left=j+1;
                int right=nums.length-1;
                while(left<right)
                {
                    long s=(long)nums[i]+nums[j]+nums[left]+nums[right];
                 if(s==target){
                    so.add(Arrays.asList(nums[i],nums[j],nums[left],nums[right]));
                    while(left<right&&nums[left]==nums[left+1])
                    {
                        left++;
                    }
                    while(left<right&&nums[right]==nums[right-1])
                    {
                        right--;
                    }
                    right--;
                    left++;
                 }
                 else if(s<target)
                 {
                    left++;
                 }
                 else
                 {
                    right--;
                 }
                }
            }
        }
        return so;
    }
    public static void main(String args[])
    {
        int arr[]={1,0,-1,0,-2,2};
        int target=0;
        System.out.print(fourSum(arr, target));
    }
}