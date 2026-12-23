class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int a1=0,a2=0,a3=0;
        for(int i=0;i<triplets.length;i++){
            if(triplets[i][0]>target[0] || triplets[i][1]>target[1] || triplets[i][2]>target[2]) continue;
            a1 = Math.max(a1,triplets[i][0]);
            a2 = Math.max(a2,triplets[i][1]);
            a3 = Math.max(a3,triplets[i][2]);
        }
        if(target[0]==a1 && target[1]==a2 && target[2]==a3){
            return true;
        }
        return false;
    }
}
