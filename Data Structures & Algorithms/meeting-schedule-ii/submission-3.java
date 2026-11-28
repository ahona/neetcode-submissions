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
    public int minMeetingRooms(List<Interval> intervals) {

        if(intervals.size() == 0) return 0;

        intervals.sort((a,b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Integer> p = new PriorityQueue<>();

        for(Interval interval: intervals){
            if(!p.isEmpty() && p.peek() <= interval.start){
                p.poll();
            }
            p.offer(interval.end);
        }

        return p.size();
    }
}
