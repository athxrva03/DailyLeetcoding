class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] maps2t = new int[128];
        int[] mapt2s = new int[128];

        for(int i = 0 ; i < s.length() ; i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if(maps2t[ch1] != mapt2s[ch2]){
                return false;
            }

            maps2t[ch1] = i + 1;
            mapt2s[ch2] = i + 1;
        }

        return true;
    }
}