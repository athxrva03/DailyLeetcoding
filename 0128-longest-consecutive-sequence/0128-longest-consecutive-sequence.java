class Solution {
    public int longestConsecutive(int[] nums) {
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