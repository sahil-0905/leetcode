class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int arrSum = 0;
        int totalSum = n * (n + 1) / 2;
        for(int i=0; i<nums.length; i++){
            arrSum += nums[i];
        }
        int diff = totalSum - arrSum;
        return diff;
    }
}