# First Bad Version

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have `n` versions `[1, 2,..., n]` and you want to find out the first bad one, which causes all the following ones to be bad.

You are given an API `bool isBadVersion(version)` which returns whether `version` is bad. Implement a function to find the first bad version. You should minimize the number of calls to the API.

 

Original
Java
 **Example 1:** 

```
Input:
int n = 5;
int bad = 4;
Output: 4
Explanation:
call isBadVersion(3) -> false
call isBadVersion(5) -> true
call isBadVersion(4) -> true
Then 4 is the first bad version.

```

 **Example 2:** 

```
Input:
int n = 1;
int bad = 1;
Output: 1

```

 

 **Constraints:** 

- `1 <= bad <= n <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 14 ms (beats 64.71%)  
**Memory:** 41.5 MB (beats 52.66%)  
**Submitted:** 2027-01-01T16:30:48.749Z  

```java
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left=1;
        int right=n;
        int first_bad=n;

        while(left<=right){
            int mid=left+(right-left)/2;
            if(isBadVersion(mid)){
                first_bad=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return first_bad;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/first-bad-version/)