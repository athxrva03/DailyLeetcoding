class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for(int n : nums){
            totalSum += n;
        }

        int lSum = 0;
        for(int i = 0 ; i < nums.length ; i++){
            int rSum = totalSum - lSum - nums[i];

            if(lSum == rSum){
                return i;
            }

            lSum += nums[i];
        }

        return -1;
    }
}