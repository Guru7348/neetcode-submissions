class KthLargest {

    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int size = 0;

    public KthLargest(int k, int[] nums) {
        size = k;
        for(int i=0;i<nums.length;i++){
            pq.offer(nums[i]);
            if((pq.size() > k)) pq.poll();
        }

    }
    
    public int add(int val) {
        pq.offer(val);
        if(pq.size() > size){
            pq.poll();
        }
        return pq.peek();
    }
}
