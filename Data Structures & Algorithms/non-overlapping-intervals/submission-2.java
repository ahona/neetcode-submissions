class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        int erase=0;
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1], b[1]));
        int prevEnd = Integer.MIN_VALUE;

        for(int i=0; i<intervals.length; i++){

            if(prevEnd>intervals[i][0]){
                erase++;
            }else{
                prevEnd=intervals[i][1];
            }
        }
        return erase;
    }
}
