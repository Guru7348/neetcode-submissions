class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;
        TreeMap<Integer,Integer> freqMap = new TreeMap<>();
        for(int i=0;i<hand.length;i++){
            freqMap.put(hand[i],freqMap.getOrDefault(hand[i],0)+1);
        }
        while(!freqMap.isEmpty()){
            int start = freqMap.firstKey();
            for(int i=0;i<groupSize;i++){
                int key = start+i;
                if(!freqMap.containsKey(key)){
                    return false;
                }
                if(freqMap.get(key) == 1){
                    freqMap.remove(key);
                }else{
                    freqMap.put(key,freqMap.get(key)-1);
                }
            }
        }
        return true;
    }
}
