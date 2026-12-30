class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        List<String> ls=new ArrayList<>();
        for(int i=0;i<n;i++){
            String str= arr[i];
            boolean isDistinct=true;
            for(int j=0;j<n;j++){
                if(j==i) continue;
                if(arr[j].equals(str)){
                    isDistinct= false;
                    break;
                }
            }
            if(isDistinct){
                ls.add(str);
            }
        }
        if(ls.size()<k){
            return "";
        }
        return ls.get(k-1);
    }
}