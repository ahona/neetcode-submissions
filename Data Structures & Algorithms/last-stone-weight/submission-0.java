class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> pq = new PriorityQueue<>(stones.length, (a,b) -> b - a);
        int stone1 = -1, stone2 =-1;
        for(int i=0; i<stones.length; i++){
            pq.add(stones[i]);
        }

        while(!pq.isEmpty()){
         stone1 = pq.poll();
            if(!pq.isEmpty()){
             stone2 = pq.poll();
              if(stone1 == stone2) {
                stone1=-1;
                stone2=-1;
                continue;
              }
              else if(stone1<stone2){
                int newStone = stone2-stone1;
                pq.add(newStone);
              }else{
                int newStone = stone1-stone2;
                pq.add(newStone);

              }

            }
        }

        if(stone1!=-1) return stone1;
        else return 0;  
    }
}
