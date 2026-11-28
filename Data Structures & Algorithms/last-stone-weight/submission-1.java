class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> pq = new PriorityQueue<>(stones.length, (a,b) -> b - a);
        int stone1 = -1, stone2 =-1;
        for(int i=0; i<stones.length; i++){
            pq.add(stones[i]);
        }

        while(pq.size() > 1){
         stone1 = pq.poll();
         stone2 = pq.poll();
              if(stone1<stone2){
                int newStone = stone2-stone1;
                pq.add(newStone);
              }else{
                int newStone = stone1-stone2;
                pq.add(newStone);
              }
        }

        return pq.size() ==1 ? pq.peek():0;
    }
}
