class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> hm= new HashMap<>();
        int n=edges[0].length;
        int ans=-1;
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                hm.put(edges[i][j],hm.getOrDefault(edges[i][j],0)+1);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                if(hm.get(edges[i][j])==n){
                    ans=edges[i][j];
                    break;
                }
            }
        }
        return ans;
    }
}