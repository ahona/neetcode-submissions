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

        intervals.sort((a,b) -> Integer.compare(a.start, b.start));
        List<Integer> list = new ArrayList<>();

        for(Interval interval : intervals){

            if(!list.isEmpty() && list.get(list.size()-1)>interval.start){
                return false;
            }else{
                list.add(interval.end);
            }

        }

        return true; 

    }
}
