class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length - 1;
        
        int[] ans = new int[temperatures.length];
        
        Stack<Integer> st = new Stack<>();

        for(int i = 0 ; i <= n ; i++){
        
            while(!st.isEmpty() && temperatures[st.peek()] < temperatures[i]){
                ans[st.peek()] = i - st.peek();
                st.pop();
            }
            st.push(i);
        }

        while(!st.isEmpty()){
            ans[st.peek()] = 0;
            st.pop();
        }

        return ans;
    }
}