// 452. Minimum Number of Arrows to Burst Balloons

import java.util.*;

class Solution452 {
    public int findMinArrowShots(int[][] points) {
        
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

        int end = points[0][1];
        int i = 0;
        int arrows = 0;

        while(i < points.length){

            while(i < points.length && points[i][0] <= end) i++;
            arrows++;
            if(i < points.length) end = points[i][1];
        }

        return arrows;
    }
}