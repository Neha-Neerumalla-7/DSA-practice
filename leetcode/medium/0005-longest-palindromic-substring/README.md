# Longest Palindromic Substring

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, return *the longest* *palindromic* *substring* in `s`.

 

Original
Java
 **Example 1:** 

```
Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.

```

 **Example 2:** 

```
Input: s = "cbbd"
Output: "bb"

```

 

 **Constraints:** 

- `1 <= s.length <= 1000`
- `s` consist of only digits and English letters.

## Solution

**Language:** Java  
**Runtime:** 158 ms (beats 19.42%)  
**Memory:** 43.2 MB (beats 54.27%)  
**Submitted:** 2026-12-18T16:33:24.865Z  

```java
class Solution {
    private boolean check(int i,int j,String s){
        int p1=i;
        int p2=j-1;
        while(p1<p2){
            if(s.charAt(p1)!=s.charAt(p2)){
                return false;
            }
            p1++;
            p2--;
        }
        return true;

    }
    public String longestPalindrome(String s) {
        int n=s.length();
        for(int i=n;i>0;i--){
            for(int j=0;j<=n-i;j++){
                if(check(j,j+i,s)){
                    return s.substring(j,j+i);
                }

            }
        }  
        return "" ;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-palindromic-substring/)