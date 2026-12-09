# Basic Calculator

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a string `s` representing a valid expression, implement a basic calculator to evaluate it, and return  *the result of the evaluation*.

 **Note:**  You are  **not**  allowed to use any built-in function which evaluates strings as mathematical expressions, such as `eval()`.

 

Original
Java
 **Example 1:** 

```
Input: s = "1 + 1"
Output: 2

```

 **Example 2:** 

```
Input: s = " 2-1 + 2 "
Output: 3

```

 **Example 3:** 

```
Input: s = "(1+(4+5+2)-3)+(6+8)"
Output: 23

```

 

 **Constraints:** 

- 1 <= s.length <= 3 * 105
- s consists of digits, '+', '-', '(', ')', and ' '.
- s represents a valid expression.
- '+' is not used as a unary operation (i.e., "+1" and "+(2 + 3)" is invalid).
- '-' could be used as a unary operation (i.e., "-1" and "-(2 + 3)" is valid).
- There will be no two consecutive operators in the input.
- Every number and running calculation will fit in a signed 32-bit integer.

## Solution

**Language:** Java  
**Runtime:** 10 ms (beats 82.54%)  
**Memory:** 46 MB (beats 62.13%)  
**Submitted:** 2026-12-09T17:49:24.300Z  

```java
class Solution {
    public int calculate(String s) {
       int n=s.length();
       Stack<Integer> st=new Stack<>();
       int res=0;
       int cur=0;
       int sign=1;
       for(int i=0;i<n;i++){
        char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                cur=cur*10 +(ch-'0');
            }
            else if(ch=='+'){
                res+=cur*sign;
                sign=1;
                cur=0;

            }
            else if(ch=='-'){
                res+=cur*sign;
                sign=-1;
                cur=0;

            }
            else if(ch=='('){
                st.push(res);
                st.push(sign);
                res=0;
                sign=1;
                cur=0;
            }
            else if(ch==')'){
                res+=cur*sign;
                cur=0;
                res*=st.pop();
                res+=st.pop();
            }
       }
       res+=sign*cur;
       return res;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/basic-calculator/)