class Obj{
    int nextAvailable;
    char character;
    int freq;

    public Obj(int a,char b, int c){
        nextAvailable = a;
        character = b;
        freq = c;
    }
}

class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Obj> timeQueue = new PriorityQueue<>((a,b)->Integer.compare(a.nextAvailable,b.nextAvailable));
        PriorityQueue<Obj> pq = new PriorityQueue<>((a,b)->Integer.compare(b.freq,a.freq));
        int timelapse = 0;
        Map<Character,Integer> freqMap = new HashMap<>();
        for(int i=0;i<tasks.length;i++){
            freqMap.put(tasks[i],freqMap.getOrDefault(tasks[i],0)+1);
        }
        for(Map.Entry<Character,Integer> set : freqMap.entrySet()){
            pq.offer(new Obj(0,set.getKey(),set.getValue()));
        }

        while(!pq.isEmpty() || !timeQueue.isEmpty()){

            while(!timeQueue.isEmpty() && (timeQueue.peek().nextAvailable <= timelapse)){
                pq.add(timeQueue.poll());
            }
            if(pq.isEmpty()){
                timelapse = timeQueue.peek().nextAvailable;
                continue;
            }

            Obj obj = pq.poll();
            obj.freq = obj.freq-1;
            obj.nextAvailable = obj.nextAvailable+n+1;
            if(obj.freq != 0){
                timeQueue.add(obj);
            }
            timelapse++;
        }

        return timelapse;
    }
}
