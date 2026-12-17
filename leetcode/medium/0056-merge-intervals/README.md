# Merge Intervals

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of `intervals` where `intervals[i] = [starti, endi]`, merge all overlapping intervals, and return *an array of the non-overlapping intervals that cover all the intervals in the input*.

 

Original
Java
 **Example 1:** 

```
Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].

```

 **Example 2:** 

```
Input: intervals = [[1,4],[4,5]]
Output: [[1,5]]
Explanation: Intervals [1,4] and [4,5] are considered overlapping.

```

 **Example 3:** 

```
Input: intervals = [[4,7],[1,4]]
Output: [[1,7]]
Explanation: Intervals [1,4] and [4,7] are considered overlapping.

```

 

 **Constraints:** 

- `1 <= intervals.length <= 104`
- `intervals[i].length == 2`
- `0 <= starti <= endi <= 104`

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 45.37%)  
**Memory:** 48.7 MB (beats 37.68%)  
**Submitted:** 2026-12-17T17:38:03.539Z  

```java
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));
        List <int[]> merged =new ArrayList<>(); 
        int n=intervals.length;
        int m=intervals[0].length;
        int[] ans=intervals[0];
        for(int i=1;i<n;i++){
            if(intervals[i][0]<=ans[1]){
                ans[1]=Math.max(ans[1],intervals[i][1]);
            }
            else{
                merged.add(ans);
                ans=intervals[i];
            }
        }
        merged.add(ans);
        return merged.toArray(new int[merged.size()][]);


    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/merge-intervals/)