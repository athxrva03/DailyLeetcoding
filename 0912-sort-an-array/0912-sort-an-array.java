class Solution {
    public int[] sortArray(int[] nums) 
    {
        quicksort(nums , 0 , nums.length - 1);
        return nums;
    }

    public void quicksort(int[] nums , int low , int high){
        if(low > high){
            return;
        }
        int part = partition(nums , low , high);
        quicksort(nums , low , part - 1);
        quicksort(nums , part + 1 ,  high);
    }

    public int partition(int[] nums , int low , int high){
        int mid = low + (high-low)/2;

        int a = nums[low];
        int b = nums[mid];
        int c = nums[high];
        int median = Math.max(Math.min(a, b), Math.min(Math.max(a , b), c));
        int idx = a == median ? low : (b == median ? mid : high);
        swap(idx,high,nums);
        int pivot = nums[high];
        int i = low - 1;

        for(int j = low ; j < high ;j++ ){
            if(nums[j] < pivot){
                i++;
                swap(i , j , nums);
            }
        }
        swap(i+1 , high , nums);

        return i+1;
    }

    public void swap(int i , int j , int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
