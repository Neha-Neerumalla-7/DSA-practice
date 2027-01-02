class Solution {
    public int maximumPowerValue(int n) {
        long mod=1000000007;
        int l=0;
        int r=n-1;
        while(l<r){
            int mid=(l+r)/2;
            int x=n-mid;
            double a=mid*Math.log(x);
            double b=(x>1)?(mid+1)*Math.log(x-1):Double.NEGATIVE_INFINITY;
            if(b>a){
                l=mid+1;
                
            }
            else{
                r=mid;
            }
        }
        int x=n-l;
        int y=l;
        return (int)modPow(x,y,mod);
    }
    public long modPow(long base, long exp,long mod){
        long res=1;
        while(exp>0){
            if(exp%2==1){
                res=(res*base)%mod;
            }
            base=(base*base)%mod;
            exp/=2;
        }
        return res;
    }
}