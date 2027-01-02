class Solution {
    public int maximumPowerValue(int n) {
        long x=n/2;
        long y=n-x;
        long mod=1000000007;
        return (int)((x*y)%mod);
    }
}