import java.util.*;
class Solution {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] arr = new int[nums1.length + nums2.length];
        for(int i=0;i<nums1.length;i++)
        {
            arr[i]=nums1[i];
        }
        for(int i=0;i<nums2.length;i++)
        {
            arr[i+nums1.length]=nums2[i];
        }
        Arrays.sort(arr);
        return ((arr.length%2!=0)?arr[arr.length/2]:(arr[arr.length/2]+arr[arr.length/2-1])/2.0);
    }
    public static void main(String args[])
    {
        int []a={2,3,1};
        int []b={4,5};
        System.out.println(findMedianSortedArrays(a, b));
    }
}