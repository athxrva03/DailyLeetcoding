class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);

        int l = 0 ;
        int r = nums.length - 1;
        while(l < r){
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l++;
            r--;
        }

        return (nums[0] - 1) * (nums[1] -1);
    }
}