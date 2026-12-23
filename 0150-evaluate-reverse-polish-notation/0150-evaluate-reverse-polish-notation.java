class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for(int i = 0 ; i < tokens.length ; i++){
            if(tokens[i].equals("+") || tokens[i].equals("-") || tokens[i].equals("*") || tokens[i].equals("/")){
                int n2 = st.pop();
                int n1 = st.pop();
                char ch = tokens[i].charAt(0);
                st.push(operation(n1,n2,ch));
            }else{
                st.push(Integer.parseInt(tokens[i]));
            }
        }
        return st.pop();
    }

    public int operation(int a , int b , char op){
        switch(op){
            case '+' : return a + b;
            case '-' : return a - b;
            case '*' : return a * b;
            case '/' : return a / b;
            default : return 0;
        }
    }
}