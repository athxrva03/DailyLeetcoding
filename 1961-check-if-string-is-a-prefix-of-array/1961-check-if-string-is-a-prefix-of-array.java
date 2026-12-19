class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String[] can = new String[words.length];

        can[0] = words[0];
        for(int i = 1 ; i < words.length ; i++){
            can[i] = can[i-1] + words[i];
        }

        for(int i = 0 ; i < can.length ; i++){
            if(s.equals(can[i])){
                return true;
            }
        }

        return false;
    }
}