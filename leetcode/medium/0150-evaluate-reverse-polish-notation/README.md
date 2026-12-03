# Evaluate Reverse Polish Notation

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array of strings `tokens` that represents an arithmetic expression in a Reverse Polish Notation.

Evaluate the expression. Return  *an integer that represents the value of the expression*.

 **Note**  that:

- The valid operators are '+', '-', '*', and '/'.
- Each operand may be an integer or another expression.
- The division between two integers always truncates toward zero.
- There will not be any division by zero.
- The input represents a valid arithmetic expression in a reverse polish notation.
- The answer and all the intermediate calculations can be represented in a 32-bit integer.

 

Original
Java
 **Example 1:** 

```
Input: tokens = ["2","1","+","3","*"]
Output: 9
Explanation: ((2 + 1) * 3) = 9

```

 **Example 2:** 

```
Input: tokens = ["4","13","5","/","+"]
Output: 6
Explanation: (4 + (13 / 5)) = 6

```

 **Example 3:** 

```
Input: tokens = ["10","6","9","3","+","-11"," *","/","* ","17","+","5","+"]
Output: 22
Explanation: ((10  *(6 / ((9 + 3)*  -11))) + 17) + 5
= ((10  *(6 / (12*  -11))) + 17) + 5
= ((10 * (6 / -132)) + 17) + 5
= ((10 * 0) + 17) + 5
= (0 + 17) + 5
= 17 + 5
= 22

```

 

 **Constraints:** 

- 1 <= tokens.length <= 104
- tokens[i] is either an operator: "+", "-", "*", or "/", or an integer in the range [-200, 200].

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 53.22%)  
**Memory:** 46.3 MB (beats 7.20%)  
**Submitted:** 2026-12-03T12:36:38.208Z  

```java
class Solution {
    public int evalRPN(String[] tokens) {
        int n=tokens.length;
        Stack<String> st=new Stack<>();
        for(int i=0;i<n;i++){
            if(tokens[i].equals("+")||tokens[i].equals("-")|| tokens[i].equals("*")||tokens[i].equals("/")){
                int a=Integer.parseInt(st.pop());
                int b=Integer.parseInt(st.pop());
                if(tokens[i].equals("+")){
                    st.push(Integer.toString(a+b));
                }
                else if(tokens[i].equals("-")){
                    st.push(Integer.toString(b-a));
                }
                else if(tokens[i].equals("*")){
                    st.push(Integer.toString(a*b));
                }
                else{
                    st.push(Integer.toString(b/a));
                }
            }
            else{
                st.push(tokens[i]);
            }
        }
        String ans=st.pop();
        return Integer.parseInt(ans);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/evaluate-reverse-polish-notation/)