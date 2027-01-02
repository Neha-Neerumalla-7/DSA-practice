class Solution {
    public int scoresSum(int[] nums) {
        int tot=0;
        int n=nums.length;
        for(int j=0;j<n;j++){
            int[] freq=new int[10];
            int t=nums[j];
            while(t>0){
                int d=t%10;
                freq[d]++;
                t/=10;
            }
            for(int i=0;i<10;i++){
                if(freq[i]>=2){
                    tot+=i*freq[i];
                }
            }
            
        }
        return tot;
    }
}