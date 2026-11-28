class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length == 0) return intervals;

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));

        List<int[]> list = new ArrayList<>();

        list.add(intervals[0]);
        for(int i=1; i<intervals.length; i++){
            if(intervals[i][0]>list.get(list.size()-1)[1]){
                list.add(intervals[i]);
            }else{
                int end = Math.max(list.get(list.size()-1)[1], intervals[i][1]);
                list.get(list.size()-1)[1] = end;
            }
        }

        return list.toArray(new int[list.size()-1][]);
    }
}
