class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        if(x<70){
            int l=Math.min(t/fastRate,70-x);
            x+=l;
            t-=l*fastRate;
        }
        if(x>=70){
            int l=Math.min(t/slowRate,100-x);
            x+=l;
        }
        return x;

    }
}