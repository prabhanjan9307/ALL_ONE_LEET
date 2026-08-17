import java.util.*;
class Solution {
    public static int maxArea(int[] height) {
        int maxWater=0;
        int lp=0;
        int rp=height.length-1;
        while(lp<rp)
        {
            int ht=Math.min(height[lp],height[rp]);
            int width=rp-lp;
            int arrwater=width*ht;
            maxWater=Math.max(arrwater,maxWater);
            if(height[rp]<height[lp])
                rp--;
            else
                lp++;
        }
        return maxWater;   
    }
    public static void main(String args[])
    {
        int h[]={4,3,5,1,8,9};
        System.out.println(maxArea(h));
    }
}