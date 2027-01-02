class Solution {
    public int longestValidSubarray(int[] nums) {
        int n=nums.length;
        int max=0;
        for(int i=0;i<n;i++){
            long sum=0;
            HashSet<Integer> hs=new HashSet<>();
            for(int j=i;j<n;j++){
                sum+=nums[j];
                hs.add(nums[j]);
                int len=j-i+1;
                if(sum%len==0){
                    long avg=sum/len;
                    if(!hs.contains((int) avg)){
                        max=Math.max(max,len);
                    }
                }
            }
        }
        return max;
    }
}