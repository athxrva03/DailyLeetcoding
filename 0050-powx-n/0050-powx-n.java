class Solution {
    public double myPow(double x, int n) {
        long exp = n;
        boolean neg = exp < 0 ? true : false;
        exp = Math.abs(exp);
        double ans = 1.0;
        while(exp > 0){
            if((exp & 1) != 0){
                ans *= x;
            }
            exp >>= 1;
            if(exp > 0){
                x *= x;
            }
        }

        if(neg){
            ans = 1.0 / ans;
        }
        return ans;
    }
}