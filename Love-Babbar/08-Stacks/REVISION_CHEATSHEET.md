# ⚡ Stacks Quick Revision Cheatsheet (FAANG Interview Ready)

> **Purpose:** Har Stack question ke **Core Trigger, Invariant, aur Traps** ko 60 seconds me revise karne ke liye. Code dobara type nahi karna — sirf Stack state dry run karni hai!

---

## 🧠 The 5 Stack Patterns (Trigger Map)
1. **Matching & Adjacent Cancellation:** Open/new `push`, matching close/dupe `pop` (`LC 1047, LC 20, LC 921, LC 32, LC 71, LC 735`)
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

### 3️⃣ LeetCode 921: Minimum Add to Make Parentheses Valid
* **Pattern:** Parenthesis Balance (`Stack` $\rightarrow$ $\mathcal{O}(1)$ Counter Optimization)
* **The "Aha!" Invariant:**
  ```java
  // Approach 1: Stack (O(N) Space)
  int count = 0;
  Stack<Character> st = new Stack<>();
  for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      if (ch == '(') st.push(ch);
      else if (st.isEmpty()) count++; // unmatched ')'
      else st.pop();
  }
  return count + st.size(); // unmatched ')' + unmatched '('

  // Approach 2: Interview Follow-Up (O(1) Space — sirf '(' counter!)
  int open = 0, closeNeeded = 0;
  for (int i = 0; i < s.length(); i++) {
      if (s.charAt(i) == '(') open++;
      else if (open == 0) closeNeeded++;
      else open--;
  }
  return closeNeeded + open;
  ```
* **Interview Trap:**
  1. `st.isEmpty()` par `return count;` mat karna (`")("` case me loop aadha chhoot jaayega!) — wahin `count++` karke aage badho.
  2. Loop ke end me `return count + st.size();` bhool jaana!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Space (Stack) or $\mathcal{O}(1)$ Space (Counter).

---

### 4️⃣ LeetCode 32: Longest Valid Parentheses
* **Pattern:** Index Boundary Stack (`st.push(-1)` base wall)
* **The "Aha!" Invariant:**
  ```java
  Stack<Integer> st = new Stack<>();
  st.push(-1); // base boundary for valid length
  int maxLen = 0;

  for (int i = 0; i < s.length(); i++) {
      if (s.charAt(i) == '(') {
          st.push(i);
      } else {
          st.pop();
          if (st.isEmpty()) {
              st.push(i); // unmatched ')' becomes new boundary
          } else {
              maxLen = Math.max(maxLen, i - st.peek());
          }
      }
  }
  return maxLen;
  ```
* **Interview Trap:**
  1. Char nahi **index** push karo taaki `i - st.peek()` se contiguous length mile (`"()(()"` me index `2` wall ban kar length `2` par rokta hai).
  2. `')'` par `pop()` ke baad stack empty ho toh `st.push(i)` zaroor karo (nayi invalid boundary).
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Space.

---

### 5️⃣ LeetCode 71: Simplify Path
* **Pattern:** Matching & Cancellation (`".."` = Backspace `pop()`)
* **The "Aha!" Invariant:**
  ```java
  Stack<String> st = new Stack<>();
  for (String dir : path.split("/")) {
      if (dir.equals("") || dir.equals(".")) continue;
      else if (dir.equals("..")) {
          if (!st.isEmpty()) st.pop();
      } else {
          st.push(dir);
      }
  }
  if (st.isEmpty()) return "/";
  StringBuilder sb = new StringBuilder();
  for (String dir : st) sb.append("/").append(dir);
  return sb.toString();
  ```
* **Interview Trap:**
  1. `"/../"` case: stack empty hone par `pop()` mat karna, aur end me empty stack par `"/"` return karo.
  2. `"..."` valid folder naam hai — sirf exact `""`, `"."`, `".."` special hain (`.equals()` use karo, `==` nahi).
  3. Java `Stack` `for-each` me bottom-to-top iterate hota hai, isliye `reverse()` ki zaroorat nahi padti!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Space.

---

### 6️⃣ LeetCode 735: Asteroid Collision
* **Pattern:** Matching & Collision Cancellation (`+` Right `➔` vs `-` Left `⬅`)
* **The "Aha!" Invariant:**
  ```java
  Stack<Integer> st = new Stack<>();
  for (int curr : asteroids) {
      boolean alive = true;
      while (!st.isEmpty() && st.peek() > 0 && curr < 0) {
          if (st.peek() < -curr) st.pop();
          else if (st.peek() == -curr) { st.pop(); alive = false; break; }
          else { alive = false; break; }
      }
      if (alive) st.push(curr);
  }
  // Fill int[] ans backwards from ans.length - 1 down to 0
  ```
* **Interview Trap:**
  1. Collision **sirf** `st.peek() > 0 && curr < 0` par hota hai (`[-2, -1, 1, 2]` me koi collision nahi!).
  2. `break;` bhool gaye toh `else` me infinite loop ya `==` me mara hua asteroid pichle wale ko phod dega!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Space.

---
