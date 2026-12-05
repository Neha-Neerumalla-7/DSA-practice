class Solution {
    public String resultingString(String s) {
        int n=s.length();
        StringBuilder st=new StringBuilder();
        for(int i=0;i<n;i++){
            if(st.length()>0){
                char top=st.charAt(st.length()-1);
                int d=Math.abs(s.charAt(i)-top);
                if(d==1 ||d==25){
                    st.deleteCharAt(st.length()-1);
                    continue;
                }
            }
            st.append(s.charAt(i));
        }
        return st.toString();
    }
}