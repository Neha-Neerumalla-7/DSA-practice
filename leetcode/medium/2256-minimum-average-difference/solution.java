class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long min=Long.MAX_VALUE;
        int ans=0;
        long[] pre=new long[n+1];
        for(int i=0;i<n;i++){
            pre[i+1]=pre[i]+nums[i];
        }
        for(int i=0;i<n;i++){
            long a=pre[i+1]/(i+1);
            long b=(i==n-1)?0:((pre[n]-pre[i+1])/(n-i-1));
            long diff=Math.abs(a-b);
            if(diff<min){
                min=diff;
                ans=i;
            }

        }
        return ans;
    }
}