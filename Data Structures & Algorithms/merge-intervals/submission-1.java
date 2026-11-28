class Solution {
    public int[][] merge(int[][] intervals) {
        
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        int n=intervals.length; 
        List<int[]> list = new ArrayList<>();

        list.add(intervals[0]);
        for(int i=1;i<n; i++){
            if(list.get(list.size()-1)[1] < intervals[i][0]){
                list.add(intervals[i]);
            }else{
                int end = Math.max(intervals[i][1], list.get(list.size()-1)[1]);
                list.get(list.size()-1)[1] = end;
            }
        }

        return list.toArray(new int[list.size()][]);
    }
}
