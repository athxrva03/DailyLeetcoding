class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        int c = 0;
        for(int i = 0 ; i < 26 ; i++){
            if(freq[i] > 0){
                c++;
            }
        }

        if(c <= k){
            return 0;
        }

        int del = 0;
        Arrays.sort(freq);
        for(int i = 0 ; i < 26 && c > k ; i++){
            if(freq[i] > 0){
                del += freq[i];
                c--;
            }
        }

        return del;
    }
}