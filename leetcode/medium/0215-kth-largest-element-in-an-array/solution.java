class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());
        int n=nums.length;
        for(int i=0;i<n;i++){
            maxHeap.add(nums[i]);
        }
        for(int i=0;i<k-1;i++){
            System.out.println(maxHeap.poll());
        }
        return maxHeap.peek();
    }
}