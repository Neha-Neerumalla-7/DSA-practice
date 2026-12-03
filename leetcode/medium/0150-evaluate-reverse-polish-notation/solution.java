class Solution {
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        Stack<String> st=new Stack<>();
        for(int i=0;i<n;i++){
            if(tokens[i].equals("+")||tokens[i].equals("-")|| tokens[i].equals("*")||tokens[i].equals("/")){
                int a=Integer.parseInt(st.pop());
                int b=Integer.parseInt(st.pop());
                if(tokens[i].equals("+")){
                    st.push(Integer.toString(a+b));
                }
                else if(tokens[i].equals("-")){
                    st.push(Integer.toString(b-a));
                }
                else if(tokens[i].equals("*")){
                    st.push(Integer.toString(a*b));
                }
                else{
                    st.push(Integer.toString(b/a));
                }
            }
            else{
                st.push(tokens[i]);
            }
        }
        String ans=st.pop();
        return Integer.parseInt(ans);
    }
}