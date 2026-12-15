class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++){
            pq.offer(stones[i]);
        }

        while(pq.size()>1){
            int l = pq.poll();
            int r = pq.poll();
            if(l==r) continue;
            int result = Math.abs(l-r);
            pq.offer(result);
        }
        return pq.isEmpty() ? 0 : pq.poll();
    }
}
