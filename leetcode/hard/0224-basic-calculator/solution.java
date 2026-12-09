class Solution {
    public int calculate(String s) {
       int n=s.length();
       Stack<Integer> st=new Stack<>();
       int res=0;
       int cur=0;
       int sign=1;
       for(int i=0;i<n;i++){
        char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                cur=cur*10 +(ch-'0');
            }
            else if(ch=='+'){
                res+=cur*sign;
                sign=1;
                cur=0;

            }
            else if(ch=='-'){
                res+=cur*sign;
                sign=-1;
                cur=0;

            }
            else if(ch=='('){
                st.push(res);
                st.push(sign);
                res=0;
                sign=1;
                cur=0;
            }
            else if(ch==')'){
                res+=cur*sign;
                cur=0;
                res*=st.pop();
                res+=st.pop();
            }
       }
       res+=sign*cur;
       return res;
    }
}