// Last updated: 12/10/2026, 5:35:10 PM
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3
4        // if two pointers from starting doesn't work, then use two pointers from the back
5        int i = m - 1;
6        int j = n - 1;
7        int r = m + n - 1;
8
9        while(j >= 0) {
10            if(i >= 0 && nums1[i] >= nums2[j]) {
11                nums1[r] = nums1[i];
12                r--;
13                i--;
14            } else {
15                nums1[r] = nums2[j];
16                r--;
17                j--;
18            }
19        }
20
21        // int[] tempArray = new int[m];
22
23        // for(int i = 0; i < m; ++i) {
24        //     tempArray[i] = nums1[i];
25        // }
26
27        // int i = 0;
28        // int j = 0;
29        // int indx = 0;
30
31        // while(i < m && j < n) {
32        //     if(tempArray[i] < nums2[j]) {
33        //         nums1[indx] = tempArray[i];
34        //         i++;
35        //     } else {
36        //         nums1[indx] = nums2[j];
37        //         j++;
38        //     }
39        //     indx++;
40        // }
41
42        // // leftover lements
43        // for(int k = i; k < m; k++) {
44        //     nums1[indx++] = tempArray[k];
45        // }
46
47        // for(int k = j; k < n; k++) {
48        //     nums1[indx++] = nums2[k];
49        // }
50
51
52        // int mIndex = m - 1;
53        // int nIndex = n - 1;
54        // int r = m + n - 1;
55
56        // while(nIndex >= 0) {
57        //     if(mIndex >= 0 && nums1[mIndex] >= nums2[nIndex]) {
58        //         nums1[r] = nums1[mIndex];
59        //         mIndex--;
60        //     } else {
61        //         nums1[r] = nums2[nIndex];
62        //         nIndex--;
63        //     }
64
65        //     r--;
66        // }
67
68        // for (int j = 0, i = m; j < n; j++) {
69        //     nums1[i] = nums2[j];
70        //     i++;
71        // }
72        // Arrays.sort(nums1);
73
74    }
75}