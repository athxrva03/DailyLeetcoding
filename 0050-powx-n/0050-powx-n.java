class Solution {
    public double myPow(double x, int n) {
        long exp = n;
        
        boolean neg = exp < 0 ? true : false;
        exp = Math.abs(exp);

        double ans = power(x , exp , 1);
        return neg ? 1.0 / ans : ans;
        
    }

    public double power(double x , long n , double ans){
        if(n == 0){
            return ans;
        }

        if( (n & 1) != 0){
            ans *= x;
        }
        return power(x * x , n / 2 , ans);
    }
}