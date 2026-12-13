// Last updated: 12/13/2026, 2:01:10 PM
1class Solution {
2    public int mySqrt(int x) {
3        int low = 0;
4        int high = x;
5        int ans = 0;
6
7        while(low <= high) {
8            int mid = low + (high - low) / 2;
9
10            long square = 1L * mid * mid;
11
12            if(square <= x) {
13                ans = mid;
14                low = mid + 1; // if the answer is less than then we need to increase the low
15            } else {
16                high = mid - 1; // if the answer is more than the target value then obviously lower the mid and assign it to high
17            }
18        }
19
20        return ans;
21    }
22}