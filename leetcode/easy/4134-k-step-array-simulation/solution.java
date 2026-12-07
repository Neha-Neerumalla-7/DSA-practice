class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        int[] updated=nums.clone();
        while(k-->0){
        for(int i=0;i<n;i++){
            if(i>0 && nums[i]>nums[i-1]){
                updated[i]++;
            }
            if(i<n-1 && nums[i]<=nums[i+1]){
                updated[i]--;
            }
        }
        for(int i=0;i<n;i++){
            nums[i]=updated[i];
        }
        }
        return updated;
    }
}