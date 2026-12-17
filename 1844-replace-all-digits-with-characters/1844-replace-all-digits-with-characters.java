class Solution {
    public String replaceDigits(String s) {
        if(s.length() < 2){
            return s;
        }

        char[] chars = s.toCharArray();
        for(int i = 1 ; i < s.length() ; i += 2 ){
            char ch = chars[i-1];
            int inc = chars[i] - '0';

            char newCh =(char)(ch + inc);
            chars[i] = newCh;
        }

        return new String(chars);
    }
}