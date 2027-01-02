class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int second = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int n = Integer.parseInt(String.valueOf(ch));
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