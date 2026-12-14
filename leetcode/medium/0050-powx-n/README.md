# Pow(x, n)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Implement pow(x, n), which calculates `x` raised to the power `n` (i.e., `xn`).

 

Original
Java
 **Example 1:** 

```
Input: x = 2.00000, n = 10
Output: 1024.00000

```

 **Example 2:** 

```
Input: x = 2.10000, n = 3
Output: 9.26100

```

 **Example 3:** 

```
Input: x = 2.00000, n = -2
Output: 0.25000
Explanation: 2-2 = 1/22 = 1/4 = 0.25

```

 

 **Constraints:** 

- -100.0 < x < 100.0
- -231 <= n <= 231-1
- n is an integer.
- Either x is not zero or n > 0.
- -104 <= xn <= 104

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 97.19%)  
**Memory:** 47.8 MB (beats 9.67%)  
**Submitted:** 2026-12-14T13:40:23.680Z  

```java
class Solution {
    public static double pow(double x, int n){
        if(n==0) return 1;
        double half=pow(x,n/2);
        if(n%2==0){
            return half*half;
        }
        else{
            return half*half*x;
        }
    }
    public double myPow(double x, int n) {
        if(n<0){
            return 1/pow(x,-n);
        }
        return pow(x,n);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/powx-n/)