class KthLargest {

    PriorityQueue<Integer> pq;
    int k;

    public KthLargest(int k, int[] nums) {
      this.pq = new PriorityQueue<>(k, (a,b) -> a - b);
      this.k = k;
      if(nums.length!=0){

        if(nums.length >=k){
          for(int i=0; i<k; i++){
        pq.add(nums[i]);
      }

      for(int i=k ; i< nums.length; i++){
        pq.add(nums[i]);
        pq.poll();
      }

        }else{
           for(int i=0; i<nums.length; i++){
        pq.add(nums[i]);
      }
        }
         

      }
    }
    
    public int add(int val) {
      pq.add(val);
      while(pq.size()>k){
         pq.poll();
      }
      return pq.peek();
    }
}
