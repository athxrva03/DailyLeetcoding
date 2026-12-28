class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] maps2t = new int[128];
        int[] mapt2s = new int[128];

        Arrays.fill(maps2t , -1);
        Arrays.fill(mapt2s , -1);

        for(int i = 0 ; i < s.length() ; i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if(maps2t[ch1] != -1 && maps2t[ch1] != ch2){
                return false;
            }

            if(mapt2s[ch2] != -1 && mapt2s[ch2] != ch1){
                return false;
            }

            maps2t[ch1] = ch2;
            mapt2s[ch2] = ch1;
        }

        return true;
    }
}