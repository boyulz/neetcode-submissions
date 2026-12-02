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

// 理解错题意，以下解是一间meeting room最多可以举办几个meeting
// class Solution {
//     public int minMeetingRooms(List<Interval> intervals) {
//         PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> (a.end - b.end));
//         for (Interval interval: intervals) {
//             pq.add(interval);
//         }
//         if (pq.isEmpty()) {
//             return 0;
//         }
//         int res = 1;
//         Interval interval = pq.poll();
//         while (!pq.isEmpty()) {
//             if (interval.end <= pq.peek().start) {
//                 res += 1;
//                 interval = pq.poll();
//             } else {
//                 pq.poll();
//             }
//         }
//         return res;
//     }
// }

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.size() == 0) {
            return 0;
        }
        PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> (a.start - b.start));
        for (Interval interval: intervals) {
            pq.add(interval);
        }
        int res = 0;
        PriorityQueue<Integer> meetingRooms = new PriorityQueue<>((a, b) -> a - b);
        while (!pq.isEmpty()) {
            Interval interval = pq.poll();
            if (meetingRooms.isEmpty() || interval.start < meetingRooms.peek()) {
                meetingRooms.add(interval.end);
                res += 1;
            } else {
                meetingRooms.poll();
                meetingRooms.add(interval.end);
            }
        }
        return res;
    }
}
