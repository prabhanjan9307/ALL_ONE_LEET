
class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        long[] prefix = new long[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        return mergeSort(prefix, 0, prefix.length - 1, lower, upper);
    }

    private int mergeSort(long[] prefix, int left, int right, int lower, int upper) {
        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;

        int count = mergeSort(prefix, left, mid, lower, upper)
                  + mergeSort(prefix, mid + 1, right, lower, upper);

        int j = mid + 1;
        int k = mid + 1;

        for (int i = left; i <= mid; i++) {
            while (j <= right && prefix[j] - prefix[i] < lower) {
                j++;
            }

            while (k <= right && prefix[k] - prefix[i] <= upper) {
                k++;
            }

            count += k - j;
        }

        long[] temp = new long[right - left + 1];

        int i = left, a = mid + 1, b = 0;

        while (i <= mid && a <= right) {
            if (prefix[i] <= prefix[a]) {
                temp[b++] = prefix[i++];
            } else {
                temp[b++] = prefix[a++];
            }
        }

        while (i <= mid) {
            temp[b++] = prefix[i++];
        }

        while (a <= right) {
            temp[b++] = prefix[a++];
        }

        for (int x = 0; x < temp.length; x++) {
            prefix[left + x] = temp[x];
        }

        return count;
    }
}
