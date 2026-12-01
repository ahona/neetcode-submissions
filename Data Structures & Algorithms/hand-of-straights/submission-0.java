class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {

        if(hand == null || hand.length ==0) return false;

        if(hand.length % groupSize != 0) return false;

        TreeMap<Integer, Integer> freqMap = new TreeMap<>();

        for(int i=0; i<hand.length; i++){
            freqMap.put(hand[i], freqMap.getOrDefault(hand[i],0)+1);
        }

    

        while(!freqMap.isEmpty()){
            int startKey = freqMap.firstKey();

            for(int c=startKey; c<startKey+groupSize; c++){
                
                if(freqMap.containsKey(c)){
                    int count = freqMap.get(c);
                if(count == 1){
                    freqMap.remove(c);
                }else{
                    freqMap.put(c, count-1);
                }
                }else{
                    return false;
                }
                
            }

        }

        return true;
        
    }
}
