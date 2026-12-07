class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        int[] temp = new int[n];
        int index = 0;

        // Copy last k elements
        for (int i = n - k; i < n; i++) {
            temp[index] = nums[i];
            index++;
        }

        // Copy remaining elements
        for (int i = 0; i < n - k; i++) {
            temp[index] = nums[i];
            index++;
        }

        // Copy temp into original array
        for (int i = 0; i < n; i++) {
            nums[i] = temp[i];
        }
    }
}