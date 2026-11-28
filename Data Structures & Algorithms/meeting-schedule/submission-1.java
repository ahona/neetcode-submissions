/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {

        if(intervals.size() == 0) return true;

        int[][] slots = new int[intervals.size()][2];
        int c=0;
        for(Interval x: intervals){

            slots[c][0]=x.start;
            slots[c][1]=x.end;
            c++;
        }


        Arrays.sort(slots, (a,b) -> Integer.compare(a[0],b[0]));

        for(int i=1; i<slots.length; i++){
            if(slots[i-1][1]>slots[i][0]){
                return false;
            }
        }
        return true; 
    }
}
