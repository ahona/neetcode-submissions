class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

        //Input: intervals = [[1,3],[2,3],[3,7],[6,6]], queries = [2,3,1,7,6,8]

        //sort intervals by start time
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));

        //sort queries and retain index position
        int[][] sortedQueries = new int[queries.length][2];
        for(int i=0; i<queries.length; i++){
            sortedQueries[i][0]=queries[i];
            sortedQueries[i][1]=i;
        }
        Arrays.sort(sortedQueries, (a,b) -> Integer.compare(a[0],b[0]));

        int[] result = new int[queries.length];


        PriorityQueue<int[]> p = new PriorityQueue<>((a,b) -> Integer.compare(a[0],b[0]));
        int i=0;

        for(int[] query : sortedQueries){

            int q = query[0];
            int index=query[1];

            while(i<intervals.length && intervals[i][0] <= q){
                int start = intervals[i][0];
                int end = intervals[i][1];

                int len = end-start+1;

                p.offer(new int[]{len, end});
                i++;
            }

            while(!p.isEmpty() && p.peek()[1] < q){
                p.poll();
            }

            if(p.isEmpty()){
                result[index] = -1;
            }else{
                result[index] = p.peek()[0];
            }

        }

        return result;
        
    }
}
