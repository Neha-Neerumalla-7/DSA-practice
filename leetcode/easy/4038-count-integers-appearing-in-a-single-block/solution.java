class Solution {
    public int countSpecialIntegers(int[] nums) {
        int n=nums.length;
        int[] cnt=new int[101];
        int ans=0;
        for(int i=0;i<n;i++){
            if(i==0 ||nums[i-1]!=nums[i]){
                cnt[nums[i]]++;
            }
        }
        for(int c:cnt){
            if(c==1) ans++;
            }
            
        return ans;
    }
}