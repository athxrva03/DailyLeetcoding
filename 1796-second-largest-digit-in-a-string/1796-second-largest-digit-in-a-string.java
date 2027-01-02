class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;
        for(int i = 0; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int n = ch - '0';
                if(max < n ){
                    second = max;
                    max = n;
                }else if(max > n && second < n){
                    second = n;
                }
            }
        }
        return second;
    }
}