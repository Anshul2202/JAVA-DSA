// 2406 - Divide Intervals Into Minimum Number of Groups

import java.util.*;

class Solution2406 {
    public int minGroups(int[][] intervals) {
        
        int[] arrival = new int[intervals.length];
        int[] dep = new int[intervals.length];

        for(int i = 0; i < intervals.length; i++){
            arrival[i] = intervals[i][0];
            dep[i] = intervals[i][1];
        }

        Arrays.sort(arrival);
        Arrays.sort(dep);

        int i = 0, j = 0;
        int cnt = 0, max = 0;
        while(i < arrival.length){
            if(arrival[i] <= dep[j]){
                cnt++;
                i++;
            }
            else{
                cnt--;
                j++;
            }

            max = Math.max(max , cnt);
        }

        return max;
    }
}