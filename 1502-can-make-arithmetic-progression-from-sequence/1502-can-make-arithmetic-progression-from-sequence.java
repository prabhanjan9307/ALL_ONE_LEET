class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        int a=arr[0];
        int b=arr[1]-a;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]-a==b)
                a=arr[i];
            else
                return false;
        }
        return true;
    }
}