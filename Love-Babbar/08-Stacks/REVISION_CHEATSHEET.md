# ⚡ Stacks Quick Revision Cheatsheet (FAANG Interview Ready)

> **Purpose:** Har Stack question ke **Core Trigger, Invariant, aur Traps** ko 60 seconds me revise karne ke liye. Code dobara type nahi karna — sirf Stack state dry run karni hai!

---

## 🧠 The 5 Stack Patterns (Trigger Map)
1. **Matching & Adjacent Cancellation:** Open/new `push`, matching close/dupe `pop` (`LC 1047, LC 20, LC 921, LC 71, LC 735`)
2. **Monotonic Stack:** Next/Previous Greater or Smaller (`LC 496, LC 503, LC 739, LC 901, LC 402, LC 84, LC 85`)
3. **Nested State Saving:** Bracket ke andar bracket (`LC 394, LC 150`)
4. **Stack + Recursion:** Sort/Reverse/Middle without extra space (`Lec 107–108`)
5. **Custom DS / Elimination:** `LC 155, LC 1472`, Celebrity Problem

---

## 🃏 Flashcards

### 1️⃣ LeetCode 1047: Remove All Adjacent Duplicates In String
* **Pattern:** Matching & Adjacent Cancellation (LIFO Pairing)
* **The "Aha!" Invariant:**
  ```java
  Stack<Character> st = new Stack<>();
  for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      if (!st.isEmpty() && st.peek() == ch) st.pop();
      else st.push(ch);
  }
  StringBuilder sb = new StringBuilder();
  while (!st.isEmpty()) sb.append(st.pop());
  return sb.reverse().toString();
  ```
* **Interview Trap:** Stack se `pop()` ulta order deta hai, isliye `sb.reverse()` zaroori hai! Java me `s.charAt(i)` aur `st.peek()` use hota hai (`s[i]` / `st.top()` nahi).
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Space.

---

### 2️⃣ LeetCode 20: Valid Parentheses
* **Pattern:** Matching & LIFO Bracket Order
* **The "Aha!" Invariant:**
  ```java
  Stack<Character> st = new Stack<>();
  for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      if (ch == '(' || ch == '[' || ch == '{') {
          st.push(ch);
      } else {
          if (st.isEmpty()) return false;
          char top = st.pop();
          if ((ch == ')' && top != '(') ||
              (ch == ']' && top != '[') ||
              (ch == '}' && top != '{')) return false;
      }
  }
  return st.isEmpty();
  ```
* **Interview Trap:**
  1. Closing bracket aane par `st.isEmpty()` pehle check karo (`")"` case).
  2. End me `return true;` nahi, **`return st.isEmpty();`** karo (`"(("` case)!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Space.

---
