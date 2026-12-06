class Solution {
    private boolean check(int i,int j,String s){
        int p1=i;
        int p2=j-1;
        while(p1<p2){
            if(s.charAt(p1)!=s.charAt(p2)){
                return false;
            }
            p1++;
            p2--;
        }
        return true;

    }
    public String longestPalindrome(String s) {
        int n=s.length();
        for(int i=n;i>0;i--){
            for(int j=0;j<=n-i;j++){
                if(check(j,j+i,s)){
                    return s.substring(j,j+i);
                }

            }
        }  
        return "" ;
    }
}