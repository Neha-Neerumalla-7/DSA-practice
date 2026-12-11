# Subsequence After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `s` and `t` consisting of lowercase English letters.

You may choose  **at most**  one index in `s` and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "cat", t = "chat"

 **Output:**  true

 **Explanation:** 

- Replace s[1] from 'a' to 'h'. The resulting string is "cht".
- "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

 **Example 2:** 

 **Input:**  s = "plane", t = "apple"

 **Output:**  false

 **Explanation:** 

- The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while preserving the required order.
- Even after replacing any one character in s, it is impossible to make s a subsequence of t.

 

 **Constraints:** 

- 1 <= s.length, t.length <= 105
- s and t consist only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 25 ms (beats 16.18%)  
**Memory:** 47.6 MB (beats 25.00%)  
**Submitted:** 2026-12-11T14:14:16.867Z  

```java
class Solution {
    public static boolean subsequence(String s,String t){
        if(s.length()>t.length()){
            return false;
        }
        int i=0;int j=0;
        while(i<s.length()&& j<t.length()){
            if(s.charAt(i)==t.charAt(j)){
                i++;
            }
            j++;
        }
        return i==s.length();
    }
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();
        int prefixEnd[]=new int[n+1];
        int suffixStart[]=new int[n+1];
        if(n>m){
            return false;
        }
        if(subsequence(s,t)){
            return true;
        }
        prefixEnd[0]=-1;
        int j=0;
        for(int i=0;i<n;i++){
            while(j<m && s.charAt(i)!=t.charAt(j)){
                j++;
            }
            if(j<m){
                prefixEnd[i+1]=j;
                j++;
            }
            else{
                prefixEnd[i+1]=-1;
            }
        }
        suffixStart[n]=m;
        j=m-1;
        for(int i=n-1;i>=0;i--){
            while(j>=0 && s.charAt(i)!=t.charAt(j)){
                j--;
            }
            if(j>=0){
                suffixStart[i]=j;
                j--;
            }
            else{
                suffixStart[i]=-1;
            }
        }
        for(int i=0;i<n;i++){
            if(i>0 && prefixEnd[i]==-1){
                continue;
            }
            if(suffixStart[i+1]==-1){
                continue;
            }
            if((suffixStart[i+1]-prefixEnd[i])>=2){
                return true;
            }
        }
        return false;

        

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/)