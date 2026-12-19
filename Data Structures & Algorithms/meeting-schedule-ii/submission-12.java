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
    public class pair{
        int event;
        int delta;
        public pair(int event, int delta){
            this.event=event;
            this.delta=delta;
        }
    }
    public int minMeetingRooms(List<Interval> intervals) {

        PriorityQueue<pair>pq= new PriorityQueue<>((a,b)->{

            if(a.event==b.event){
               return a.delta-b.delta;
            }
            return a.event-b.event;
        });

        for(int i=0;i<intervals.size();i++){

            pq.offer(new pair(intervals.get(i).start,1));
             pq.offer(new pair(intervals.get(i).end,-1));
            
        }
        int max=0;
        int count=0;

        while(!pq.isEmpty()){
            pair p1= pq.poll();
            count+=p1.delta;
            max=Math.max(max,count);
            
        }


return max;






    }
}
