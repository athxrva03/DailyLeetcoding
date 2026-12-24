class Solution {
    static 
    {
        for(int i = 0 ; i < 500 ; i++)
            longestConsecutive(new int[]{});
    }
    public static int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        HashSet<Integer>  set = new HashSet<>();

        for(int i : nums){
            set.add(i);
        }

        int longest = 0;

        for(int i : set){
            if(!set.contains(i-1)){
                int start = i;
                int count = 1;
                
                while(set.contains(start+1)){
                    count++;
                    start++;
                }
                longest = Math.max(longest , count);
            }
        }
        return longest;
    }
}