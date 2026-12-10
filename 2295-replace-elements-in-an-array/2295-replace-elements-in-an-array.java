class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }

        for (int j = 0; j < operations.length; j++) {
            int a = operations[j][0];   
            int b = operations[j][1];   
            int i = pos.get(a);         
            pos.remove(a);              
            nums[i] = b;                
            pos.put(b, i);              
        }
        return nums;
    }
}