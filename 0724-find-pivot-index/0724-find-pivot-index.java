class Solution {
    public int pivotIndex(int[] nums) {
        int[] pSum = new int[nums.length];
        int[] sSum = new int[nums.length];

        pSum[0] = 0;
        for(int i = 1 ; i < nums.length ; i++){
            pSum[i] = nums[i-1] + pSum[i-1];
        }

        sSum[nums.length -1] = 0;
        for(int i = nums.length - 2 ; i >= 0 ; i--){
            sSum[i] = sSum[i + 1] + nums[i + 1];
        }

        for(int i = 0 ; i < nums.length ; i++){
            if(pSum[i] == sSum[i]){
                return i;
            }
        }
        return -1;
    }
}