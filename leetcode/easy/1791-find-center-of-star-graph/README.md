# Find Center of Star Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

There is an undirected **star** graph consisting of `n` nodes labeled from `1` to `n`. A star graph is a graph where there is one **center** node and **exactly** `n - 1` edges that connect the center node with every other node.

You are given a 2D integer array `edges` where each `edges[i] = [ui, vi]` indicates that there is an edge between the nodes `ui` and `vi`. Return the center of the given star graph.

 

Original
Java
 **Example 1:** 

```
Input:
int[][] edges = new int[][]{{1, 2}, {2, 3}, {4, 2}};
Output: 2
Explanation: As shown in the figure above, node 2 is connected to every other node, so 2 is the center.

```

 **Example 2:** 

```
Input:
int[][] edges = new int[][]{{1, 2}, {5, 1}, {1, 3}, {1, 4}};
Output: 1

```

 

 **Constraints:** 

- `3 <= n <= 105`
- `edges.length == n - 1`
- `edges[i].length == 2`
- `1 <= ui, vi <= n`
- `ui != vi`
- The given `edges` represent a valid star graph.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 110.4 MB (beats 41.67%)  
**Submitted:** 2026-12-31T13:09:41.868Z  

```java
class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> hm= new HashMap<>();
        int n=edges[0].length;
        int ans=-1;
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                hm.put(edges[i][j],hm.getOrDefault(edges[i][j],0)+1);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                if(hm.get(edges[i][j])==n){
                    ans=edges[i][j];
                    break;
                }
            }
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-center-of-star-graph/)