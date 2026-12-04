class Solution {
    private int[] count, index, temp;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        count = new int[n];
        index = new int[n];
        temp = new int[n];
        for (int i = 0; i < n; i++) index[i] = i;

        mergeSort(nums, 0, n - 1);

        List<Integer> result = new ArrayList<>(n);
        for (int c : count) result.add(c);
        return result;
    }

    private void mergeSort(int[] nums, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);
        merge(nums, left, mid, right);
    }

    private void merge(int[] nums, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        int smaller = 0; 

        while (i <= mid && j <= right) {
            if (nums[index[j]] < nums[index[i]]) {
                temp[k++] = index[j++];
                smaller++;
            } else {
                count[index[i]] += smaller;
                temp[k++] = index[i++];
            }
        }
        while (i <= mid) {
            count[index[i]] += smaller;
            temp[k++] = index[i++];
        }
        while (j <= right) temp[k++] = index[j++];

        System.arraycopy(temp, left, index, left, right - left + 1);
    }
}