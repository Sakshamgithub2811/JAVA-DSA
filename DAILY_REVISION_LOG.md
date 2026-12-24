# 📅 Daily DSA Revision Log & Date-Wise History

> **Purpose:** Yeh document track karta hai ki kis tareekh (date) ko kaun-kaun se questions revise kiye gaye, unka core invariant kya tha, aur Spaced Repetition (1 - 3 - 7 - 15 - 30 Rule) ke mutabiq unki agli revision kab banti hai.

---

## 📊 Quick Summary & Progress Scoreboard
* **Current Active Streak:** `2 Days (Resumed 🔥 | 18 Total Sessions)`
* **Total Unique Questions Revised:** `37 Questions`
* **Primary Cheatsheets:**
  - 📘 [Arrays Revision Cheatsheet](file:///e:/java%20Dsa/Love-Babbar/03-Arrays/REVISION_CHEATSHEET.md)
  - 📗 [Linked List Revision Cheatsheet](file:///e:/java%20Dsa/Love-Babbar/07-LinkedList/REVISION_CHEATSHEET.md)
  - 📙 [Stacks Revision Cheatsheet](file:///e:/java%20Dsa/Love-Babbar/08-Stacks/REVISION_CHEATSHEET.md)
  - ☕ [Java DSA Syntax Cheatsheet](file:///e:/java%20Dsa/JAVA_DSA_SYNTAX_CHEATSHEET.md)
  - 📋 [10-Day Spaced Schedule](file:///e:/java%20Dsa/DAILY_REVISION_SCHEDULE.md)

---

## 🗓️ Date-Wise Revision Journal (Log Entries)

### 🔹 2026-12-22 (Tuesday) — *[COMPLETED]*
* **Session Focus:** Arrays Day-8 (`LC 26, 27, 977`) + Stacks Day-8 Permanent (`LC 1047, 20`)
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 26: Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)** | Arrays / Day-8 Permanent | `officer = 0`; `nums[cm] != nums[officer]` $\rightarrow$ `officer++`, `nums[officer] = nums[cm]` | ⭐⭐⭐ Muscle Memory |
| 2 | **[LC 27: Remove Element](https://leetcode.com/problems/remove-element/)** | Arrays / Day-8 Permanent | `writer = 0`; `nums[reader] != val` $\rightarrow$ `nums[writer++] = nums[reader]` | ⭐⭐⭐ Muscle Memory |
| 3 | **[LC 977: Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)** | Arrays / Day-8 Permanent | Compare `leftSq` vs `rightSq`, fill `res[k]` from $k = n - 1$ down to `0` | ⭐⭐⭐ Muscle Memory |
| 4 | **[LC 1047: Remove All Adjacent Duplicates In String](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/)** | Stacks / Day-8 Permanent | `!st.isEmpty() && st.peek() == ch` $\rightarrow$ `pop()`, else `push()`; `return sb.reverse().toString();` | ⭐⭐⭐ Muscle Memory |
| 5 | **[LC 20: Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)** | Stacks / Day-8 Permanent | Open push; close par `isEmpty()` + mismatch guard, end me `return st.isEmpty();` | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-12-21 (Monday) — *[COMPLETED]*
* **Session Focus:** Stacks Revision (`LC 735, 32, 71`) + Arrays Day-8 (`LC 75, 11, 88`) + LL Day-4 (`LC 725`)
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 735: Asteroid Collision](https://leetcode.com/problems/asteroid-collision/)** | Stacks / Collision Simulation | Only `+` (right) followed by `-` (left) collides; `while` loop pops smaller `+`, equal dono destroy, `-` survives if stack empty or top `< 0` | ⭐⭐⭐ Solid |
| 2 | **[LC 32: Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/)** | Stacks / Wall Index Trick | `-1` base wall; unmatched index acts as left wall so `i - st.peek()` gives exact length | ⭐⭐⭐ Solid |
| 3 | **[LC 71: Simplify Path](https://leetcode.com/problems/simplify-path/)** | Stacks / Path Backspace | `split("/")` $\rightarrow$ skip `""`/`"."`, `".."` pops if non-empty, `.equals()` check + `for-each` join | ⭐⭐⭐ Solid |
| 4 | **[LC 75: Sort Colors](https://leetcode.com/problems/sort-colors/)** | Arrays / Day-8 Permanent | DNF 3-pointer (`low, mid, high`); swap `2` with `high--` without `mid++` | ⭐⭐⭐ Muscle Memory |
| 5 | **[LC 11: Container With Most Water](https://leetcode.com/problems/container-with-most-water/)** | Arrays / Day-8 Permanent | Shorter wall is bottleneck $\rightarrow$ `h[l] < h[r] ? l++ : r--` | ⭐⭐⭐ Muscle Memory |
| 6 | **[LC 88: Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)** | Arrays / Day-8 Permanent | Fill backward from `k = m + n - 1` comparing `p1` vs `p2` to avoid overwrites | ⭐⭐⭐ Muscle Memory |
| 7 | **[LC 725: Split Linked List in Parts](https://leetcode.com/problems/split-linked-list-in-parts/)** | Linked List / Quotient-Remainder | `base = n / k`, `extra = n % k`, `j = 1 < partSize` walk, cut `curr.next = null`, `curr = nextPart` | ⭐⭐⭐ Solid |

---

### 🔹 2026-12-19 (Saturday) — *[COMPLETED]*
* **Session Focus:** Stacks Next-Day Lock (`LC 32 [Hard]` & `LC 71`)
* **Time Taken:** 10 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 32: Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/)** | Stacks / Wall Index Trick | `-1` base wall; unmatched index acts as left wall so `i - st.peek()` gives exact length | ⭐⭐⭐ Solid |
| 2 | **[LC 71: Simplify Path](https://leetcode.com/problems/simplify-path/)** | Stacks / Path Backspace | `split("/")` $\rightarrow$ skip `""`/`"."`, `".."` pops if non-empty, `.equals()` check + `for-each` join | ⭐⭐⭐ Solid |
| 3 | **[LC 287: Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/)** | Arrays / Floyd Day-4 | `slow = nums[slow]`, `fast = nums[nums[fast]]`; meet par `slow = 0` reset $\rightarrow$ 1-1 step | ⭐⭐⭐ Solid |

---

### 🔹 2026-12-17 (Thursday) — *[COMPLETED]*
* **Session Focus:** Stacks Batch Revision (`LC 1047, 20, 921`) + `LC 32` Solve
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 1047: Remove All Adjacent Duplicates In String](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/)** | Stacks / Adjacent Cancellation | `!st.isEmpty() && st.peek() == ch` $\rightarrow$ `pop()`, else `push()`; `return sb.reverse().toString();` | ⭐⭐⭐ Solid |
| 2 | **[LC 20: Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)** | Stacks / LIFO Matching | Open push; close par `isEmpty()` + mismatch guard, end me `return st.isEmpty();` | ⭐⭐⭐ Solid |
| 3 | **[LC 921: Minimum Add to Make Parentheses Valid](https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/)** | Stacks / Balance | Unmatched `')'` (`count++`) + unmatched `'('` (`st.size()` / `open`); `return count + st.size();` | ⭐⭐⭐ Solid |
| 4 | **[LC 32: Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/)** | Stacks / Index Boundary | Index stack with `-1` base; `')'` par `pop()` $\rightarrow$ empty toh `push(i)`, else `i - st.peek()` | ⭐⭐⭐ Solved |

---

### 🔹 2026-12-11 (Friday) — *[COMPLETED]*
* **Session Focus:** Stack & Floyd Recent Batch 1 Lock (`LC 1047, 20, 921, 287`)
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 1047: Remove All Adjacent Duplicates In String](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/)** | Stacks / Adjacent Cancellation | `!st.isEmpty() && st.peek() == ch` $\rightarrow$ `pop()`, else `push()`; `return sb.reverse().toString();` | ⭐⭐⭐ Solid |
| 2 | **[LC 20: Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)** | Stacks / LIFO Matching | Open push; close par `isEmpty()` + mismatch guard, end me `return st.isEmpty();` | ⭐⭐⭐ Solid |
| 3 | **[LC 921: Minimum Add to Make Parentheses Valid](https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/)** | Stacks / Balance | Unmatched `')'` (`count++`) + unmatched `'('` (`st.size()` / `open`); `return count + st.size();` | ⭐⭐⭐ Solid |
| 4 | **[LC 287: Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/)** | Arrays / Floyd's Cycle | `slow = nums[slow]`, `fast = nums[nums[fast]]`; meet par `slow = 0` reset $\rightarrow$ 1-1 step | ⭐⭐⭐ Solid |

---

### 🔹 2026-12-08 (Tuesday) — *[COMPLETED]*
* **Session Focus:** 6 Day-8 Permanent Unlocks (`LC 16, 18, 136, 234, 876, 141`) *(Note: Syntax Cheatsheet scan deferred to tomorrow)*
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 16: 3Sum Closest](https://leetcode.com/problems/3sum-closest/)** | Arrays / Day-8 Permanent | `i < n - 2`; separate `diff < minDiff` update from `sum < target ? left++ : right--` | ⭐⭐⭐ Solid |
| 2 | **[LC 18: 4Sum](https://leetcode.com/problems/4sum/)** | Arrays / Day-8 Permanent | Fix `i, j` + `(long)` cast overflow guard + duplicate skips (`i, j, left, right`) | ⭐⭐⭐ Solid |
| 3 | **[LC 136: Single Number](https://leetcode.com/problems/single-number/)** | Arrays / Day-8 Permanent | `ans ^= nums[i]`; paired elements cancel via $a \oplus a = 0$ | ⭐⭐⭐ Muscle Memory |
| 4 | **[LC 234: Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/)** | Linked List / Day-8 Permanent | `getMiddle` $\rightarrow$ `reverse(mid.next)` *(then optional `mid.next = null`)* $\rightarrow$ compare | ⭐⭐⭐ Solid |
| 5 | **[LC 876: Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)** | Linked List / Day-8 Permanent | `while (fast != null && fast.next != null)` (`slow` 1 step, `fast` 2 steps) | ⭐⭐⭐ Muscle Memory |
| 6 | **[LC 141: Linked List Cycle I](https://leetcode.com/problems/linked-list-cycle/)** | Linked List / Day-8 Permanent | Floyd's cycle detection (`slow == fast` meets if cycle, else `fast` hits `null`) | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-12-07 (Monday) — *[COMPLETED]*
* **Session Focus:** Next-Day Locks (`LC 725, 2816`) + Reorder List Day-4 (`LC 143`) + Day-8 Permanent Unlocks (`LC 15, 19, 160`) + `LC 11`
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 725: Split Linked List in Parts](https://leetcode.com/problems/split-linked-list-in-parts/)** | Linked List / Quotient-Remainder | `base = n / k`, `extra = n % k`, `j = 1 < partSize` walk, cut `curr.next = null`; edge `3/5=0` traced! | ⭐⭐⭐ Solid |
| 2 | **[LC 2816: Double a Number Represented as a Linked List](https://leetcode.com/problems/double-a-number-represented-as-a-linked-list/)** | Linked List / Reverse + Carry | `reverse` $\rightarrow$ `val * 2 + carry` (`% 10`, `/ 10`) + `prev` carry node $\rightarrow$ `reverse` | ⭐⭐⭐ Solid |
| 3 | **[LC 143: Reorder List](https://leetcode.com/problems/reorder-list/)** | Linked List / 4-Brick | `findMiddle` + cut `mid.next = null` + `reverseList(second)` + `mergeZigzag` | ⭐⭐⭐ Solid |
| 4 | **[LC 15: 3Sum](https://leetcode.com/problems/3sum/)** | Arrays / Day-8 Permanent | Sort + `nums[i] > 0` break + `target = -nums[i]` + duplicate skip (`right--`) | ⭐⭐⭐ Muscle Memory |
| 5 | **[LC 19: Remove Nth Node From End](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)** | Linked List / Day-8 Permanent | Dummy node + fixed $N$-gap between `fast` and `slow` | ⭐⭐⭐ Muscle Memory |
| 6 | **[LC 160: Intersection of Two LL](https://leetcode.com/problems/intersection-of-two-linked-lists/)** | Linked List / Day-8 Permanent | `pA = (pA == null) ? headB : pA.next` cancels length difference | ⭐⭐⭐ Muscle Memory |
| 7 | **[LC 11: Container With Most Water](https://leetcode.com/problems/container-with-most-water/)** | Arrays / Two Pointers | Shorter wall is bottleneck $\rightarrow$ `h[l] < h[r] ? l++ : r--` | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-12-06 (Sunday) — *[COMPLETED]*
* **Session Focus:** Two Pointers Finale Day-4 Check (`LC 75, 42, 259`) + Day-8 Permanent Lock (`LC 1752, 206`) + Merge Sorted Catchup (`LC 88`)
* **Time Taken:** 12 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 75: Sort Colors](https://leetcode.com/problems/sort-colors/)** | Arrays / DNF 3-Pointer | `low, mid, high` partition; swap `2` with `high--` without `mid++` | ⭐⭐⭐ Solid |
| 2 | **[LC 42: Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)** | Arrays / Prefix & Two Pointers | $\min(\text{leftMax}, \text{rightMax}) - \text{height}[i]$; move smaller wall `h[l] <= h[r]` | ⭐⭐⭐ Solid |
| 3 | **Triplets with Smaller Sum (GFG / LC 259)** | Arrays / Two Pointers | Sort $\rightarrow$ when `currSum < sum`, `count += (right - left); left++;` | ⭐⭐⭐ Solid |
| 4 | **[LC 1752: Check if Array Is Sorted and Rotated](https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/)** | Arrays / Day-8 Permanent | Cyclic drop count (`nums[i] > nums[(i+1) % n]`) $\le 1$ | ⭐⭐⭐ Muscle Memory |
| 5 | **[LC 206: Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)** | Linked List / Day-8 Permanent | `forward = curr.next; curr.next = prev; prev = curr; curr = forward;` | ⭐⭐⭐ Muscle Memory |
| 6 | **[LC 88: Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)** | Arrays / Backward Fill | Fill from `k = m + n - 1` down comparing `p1` vs `p2` to avoid overwrites | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-12-05 (Saturday) — *[COMPLETED]*
* **Session Focus:** Linked List Day-4 Check (`LC 82, 92`) + Tortoise-Hare Lock (`LC 876, 141`) + Day-8 Permanent Lock (`LC 142, 189`)
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 82: Remove Duplicates from Sorted List II](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/)** | Linked List / Dummy + Anchor-Scout | Skip full duplicate cluster with `prev.next = curr.next`; advance `prev` only on unique | ⭐⭐⭐ Solid |
| 2 | **[LC 92: Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/)** | Linked List / Cut-Reverse-Rehook | `leftPre` + `rightEnd`, cut `rightEnd.next = null`, reverse sublist, re-hook | ⭐⭐⭐ Solid |
| 3 | **[LC 876: Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)** | Linked List / Slow-Fast | `while (fast != null && fast.next != null)` (`slow` 1 step, `fast` 2 steps) | ⭐⭐⭐ Muscle Memory |
| 4 | **[LC 141: Linked List Cycle I](https://leetcode.com/problems/linked-list-cycle/)** | Linked List / Floyd's Cycle | `slow == fast` meets if cycle exists, else `fast` reaches null | ⭐⭐⭐ Muscle Memory |
| 5 | **[LC 142: Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/)** | Linked List / Day-8 Permanent | Meet ke baad ek pointer `head` par rakho, dono 1-1 step $\rightarrow$ cycle entry node | ⭐⭐⭐ Muscle Memory |
| 6 | **[LC 189: Rotate Array](https://leetcode.com/problems/rotate-array/)** | Arrays / Day-8 Permanent | `k %= n` $\rightarrow$ 3-step reverse (`0..n-1`, `0..k-1`, `k..n-1`) | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-12-04 (Friday) — *[COMPLETED]*
* **Session Focus:** Reorder List Next-Day Lock (`LC 143`) + Day-4 Spaced Check (`LC 16, 18, 136, 234`) + Reader-Writer Catchup (`LC 26, 27, 977`)
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 143: Reorder List](https://leetcode.com/problems/reorder-list/)** | Linked List / 4-Brick | `findMiddle` + cut `mid.next = null` + `reverseList(second)` + `mergeZigzag` | ⭐⭐⭐ Solid |
| 2 | **[LC 16: 3Sum Closest](https://leetcode.com/problems/3sum-closest/)** | Arrays / Two Pointers | Sort $\rightarrow$ track `Math.abs(sum - target) < minDiff`, instant return on `sum == target` | ⭐⭐⭐ Muscle Memory |
| 3 | **[LC 18: 4Sum](https://leetcode.com/problems/4sum/)** | Arrays / Two Pointers | Fix `i, j` + `(long)` overflow guard + duplicate skips on `i, j, left, right` | ⭐⭐⭐ Solid |
| 4 | **[LC 136: Single Number](https://leetcode.com/problems/single-number/)** | Arrays / Bit Manipulation | `ans ^= nums[i]`; paired elements cancel via $a \oplus a = 0$ | ⭐⭐⭐ Muscle Memory |
| 5 | **[LC 234: Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/)** | Linked List / Slow-Fast + Reverse | Find middle $\rightarrow$ reverse 2nd half $\rightarrow$ compare both halves | ⭐⭐⭐ Muscle Memory |
| 6 | **[LC 26: Remove Duplicates](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)** | Arrays / Reader-Writer | `officer = 0`, `nums[cm] != nums[officer]` $\rightarrow$ `officer++`, `nums[officer] = nums[cm]` | ⭐⭐⭐ Muscle Memory |
| 7 | **[LC 27: Remove Element](https://leetcode.com/problems/remove-element/)** | Arrays / Reader-Writer | `writer = 0`, `nums[reader] != val` $\rightarrow$ `nums[writer++] = nums[reader]` | ⭐⭐⭐ Muscle Memory |
| 8 | **[LC 977: Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)** | Arrays / Backward Fill | Compare `leftSq` vs `rightSq`, fill `res[k]` from $k = n - 1$ down to 0 | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-12-03 (Thursday) — *[COMPLETED]*
* **Session Focus:** Two Pointers Finale Next-Day Lock (`LC 75, 42, 259`) + Day-4 Spaced Check (`LC 15, 19, 160`)
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 75: Sort Colors](https://leetcode.com/problems/sort-colors/)** | Arrays / Counting & DNF | `low, mid, high` 3-way partition; swap `2` with `high--` without `mid++` | ⭐⭐⭐ Solid |
| 2 | **[LC 42: Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)** | Arrays / Prefix & Two Pointers | $\min(\text{leftMax}, \text{rightMax}) - \text{height}[i]$; move smaller boundary `h[l] <= h[r]` | ⭐⭐⭐ Solid |
| 3 | **Triplets with Smaller Sum (GFG / LC 259)** | Arrays / Two Pointers | Sort $\rightarrow$ when `currSum < sum`, `count += (right - left); left++;` | ⭐⭐⭐ Solid |
| 4 | **[LC 15: 3Sum](https://leetcode.com/problems/3sum/)** | Arrays / Two Pointers | `nums[i] > 0` early break + `target = -nums[i]` + duplicate skip (`right--`) | ⭐⭐⭐ Muscle Memory |
| 5 | **[LC 19: Remove Nth Node From End](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)** | Linked List / Two Pointers | Dummy node + fixed $N$-gap between `fast` and `slow` | ⭐⭐⭐ Muscle Memory |
| 6 | **[LC 160: Intersection of Two LL](https://leetcode.com/problems/intersection-of-two-linked-lists/)** | Linked List / Runner Switch | `pA = (pA == null) ? headB : pA.next` cancels length diff | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-12-02 (Wednesday) — *[COMPLETED]*
* **Session Focus:** Day-4 Spaced Check + Linked List Gold Dry Runs (`LC 82` & `LC 92`) + Week-1 Blitz
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 1752: Check if Array Is Sorted and Rotated](https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/)** | Arrays / Cyclic Invariant | Cyclic drop count (`nums[i] > nums[(i+1) % n]`) $\le 1$ | ⭐⭐⭐ Muscle Memory |
| 2 | **[LC 206: Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)** | Linked List / 3-Pointers | `forward = curr.next; curr.next = prev; prev = curr; curr = forward;` | ⭐⭐⭐ Muscle Memory |
| 3 | **[LC 82: Remove Duplicates from Sorted List II](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/)** | Linked List / Dummy + Anchor-Scout | Dummy node + skip entire duplicate cluster (`prev.next = curr.next`); move `prev` only on unique | ⭐⭐⭐ Solid |
| 4 | **[LC 92: Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/)** | Linked List / Cut-Reverse-Rehook | `leftPre` (`left-1`) + `rightEnd` (`right`), cut `rightEnd.next = null`, reverse `subhead`, re-hook | ⭐⭐⭐ Solid |
| 5 | **Week-1 Basics Blitz (`LC 167, 283, 344, 125`)** | Arrays / Two Pointers | Convergent pointers & Reader-Writer swap invariants | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-12-01 (Tuesday) — *[COMPLETED]*
* **Session Focus:** Arrays Fresh Combo (3Sum Closest, 4Sum, Single Number) + Day-4 Spaced & LL Gold
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 16: 3Sum Closest](https://leetcode.com/problems/3sum-closest/)** | Arrays / Two Pointers | Sort $\rightarrow$ Fix `i` $\rightarrow$ track `minDiff = |sum - target|`, early return if `sum == target` | ⭐⭐⭐ Solid |
| 2 | **[LC 18: 4Sum](https://leetcode.com/problems/4sum/)** | Arrays / Two Pointers | Fix `i, j` + inward pointers, `(long)` cast for overflow, skip dupes on `i, j, left, right` | ⭐⭐⭐ Solid |
| 3 | **[LC 136: Single Number](https://leetcode.com/problems/single-number/)** | Arrays / Bit Manipulation | XOR all elements (`ans ^= num`); $a \oplus a = 0$ cancels pairs | ⭐⭐⭐ Muscle Memory |
| 4 | **[LC 189: Rotate Array](https://leetcode.com/problems/rotate-array/)** | Arrays / In-Place Reversal | `k %= n` $\rightarrow$ 3-step reverse (`0..n-1`, `0..k-1`, `k..n-1`) | ⭐⭐⭐ Muscle Memory |
| 5 | **[LC 142: Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/)** | Linked List / Floyd's Math | Meet hone par ek pointer `head` par rakho, dono 1-1 step chalao $\rightarrow$ entry node | ⭐⭐⭐ Solid |
| 6 | **[LC 234: Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/)** | Linked List / Slow-Fast + Reverse | Find middle $\rightarrow$ reverse 2nd half $\rightarrow$ compare both halves | ⭐⭐⭐ Solid |

---

### 🔹 2026-11-30 (Monday) — *[COMPLETED]*
* **Session Focus:** Arrays Fresh Invariants + Linked List Unrevised Gems
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 15: 3Sum](https://leetcode.com/problems/3sum/)** | Arrays / Two Pointers | Fix $i$, Inward Two Pointers, duplicate bypass without HashSet | ⭐⭐⭐ Solid |
| 2 | **[LC 11: Container With Most Water](https://leetcode.com/problems/container-with-most-water/)** | Arrays / Two Pointers | Shorter wall is bottleneck $\rightarrow$ `h[l] < h[r] ? l++ : r--` | ⭐⭐⭐ Muscle Memory |
| 3 | **[LC 19: Remove Nth Node From End](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)** | Linked List / Two Pointers | Fast ko $n$ steps aage bhejo (Fixed $n$-gap) $\rightarrow$ slow lands at predecessor | ⭐⭐⭐ Solid |
| 4 | **[LC 160: Intersection of Two LL](https://leetcode.com/problems/intersection-of-two-linked-lists/)** | Linked List / Length Diff & Switch | Length diff offset + simultaneous walk $\rightarrow$ meets at node or null | ⭐⭐⭐ Solid |

---

### 🔹 2026-11-29 (Sunday Night) — *[COMPLETED]*
* **Session Focus:** Sorted-Rotated Array Drop Invariant + Linked List 3-Pointer Reversal
* **Time Taken:** 8 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 1752: Check if Array Is Sorted and Rotated](https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/)** | Arrays / Cyclic Invariant | Valid array me at most 1 drop (`nums[i] > nums[i+1]`) hota hai + check `nums[n-1] > nums[0]` $\rightarrow$ `count <= 1` | ⭐⭐⭐ Solid |
| 2 | **[LC 206: Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)** | Linked List / 3-Pointers | 4-step rewiring: `forward = curr.next; curr.next = prev; prev = curr; curr = forward;` | ⭐⭐⭐ Muscle Memory |

---

### 🔹 2026-11-28 (Saturday) — *[COMPLETED]*
* **Session Focus:** Array Rotations & Linked List Tortoise-Hare Cycle Detection
* **Time Taken:** 15 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 189: Rotate Array](https://leetcode.com/problems/rotate-array/)** | Arrays / In-Place Reversal | 3-Step Reverse Trick: `reverse(0, n-1)`, `reverse(0, k-1)`, `reverse(k, n-1)` | ⭐⭐⭐ Solid |
| 2 | **[LC 88: Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)** | Arrays / Two Pointers | Fill backward from `k = m + n - 1` comparing `p1` vs `p2` to avoid overwrites | ⭐⭐⭐ Solid |
| 3 | **[LC 876: Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)** | Linked List / Fast & Slow | `slow` 1 step, `fast` 2 steps (`while (fast != null && fast.next != null)`) | ⭐⭐⭐ Muscle Memory |
| 4 | **[LC 141: Linked List Cycle I](https://leetcode.com/problems/linked-list-cycle/)** | Linked List / Floyd's Cycle | `slow == fast` meets if cycle exists, else `fast` reaches null | ⭐⭐⭐ Solid |
| 5 | **[LC 142: Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/)** | Linked List / Math Proof | Meeting ke baad ek pointer `head` par rakho, dono 1-1 step chalao $\rightarrow$ cycle start node par milenge | ⭐⭐⭐ Solid |

---

### 🔹 2026-11-27 (Friday) — *[COMPLETED]*
* **Session Focus:** Reader-Writer Filtering & Digit Maths
* **Time Taken:** 12 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 26: Remove Duplicates](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)** | Arrays / Reader-Writer | `officer = 0`, if `nums[cm] != nums[officer]` $\rightarrow$ `officer++`, `nums[officer] = nums[cm]` | ⭐⭐⭐ Solid |
| 2 | **[LC 27: Remove Element](https://leetcode.com/problems/remove-element/)** | Arrays / Reader-Writer | `writer = 0`, if `nums[reader] != val` $\rightarrow$ `nums[writer++] = nums[reader]` | ⭐⭐⭐ Solid |
| 3 | **[LC 977: Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)** | Arrays / Backward Fill | `leftSq` vs `rightSq` compare, fill `res[k]` from $k = n - 1$ down to 0 | ⭐⭐⭐ Solid |
| 4 | **Basic Maths Invariants** | Mathematics | `% 10` extract, `/ 10` discard, `ans * 10 + digit` append | ⭐⭐⭐ Solid |

---

### 🔹 2026-11-26 (Thursday) — *[COMPLETED]*
* **Session Focus:** In-Place Convergent Two-Pointers & Reader-Writer Basics
* **Time Taken:** 10 Minutes
* **Logged Questions:**

| # | Question | Topic / Pattern | Core Invariant Recalled | Confidence |
| :--- | :--- | :--- | :--- | :---: |
| 1 | **[LC 167: Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)** | Arrays / Two Pointers | `sum < target -> left++`, `sum > target -> right--` (1-based index) | ⭐⭐⭐ Solid |
| 2 | **[LC 283: Move Zeroes](https://leetcode.com/problems/move-zeroes/)** | Arrays / Reader-Writer | Non-zero milte hi `swap(nums[writer++], nums[reader])` | ⭐⭐⭐ Solid |
| 3 | **[LC 344: Reverse String](https://leetcode.com/problems/reverse-string/)** | Arrays / Two Pointers | `left = 0, right = n - 1`, swap and move inward | ⭐⭐⭐ Muscle Memory |
| 4 | **[LC 125: Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)** | Arrays / Two Pointers | Skip non-alphanumeric with `Character.isLetterOrDigit`, compare lowercase | ⭐⭐⭐ Solid |

---

## 📌 Question-Wise Spaced-Repetition Tracker (Reverse Lookup)

| Question | Topic | Solved Date | Revision 1 (Next Day) | Revision 2 (Day 4) | Revision 3 (Day 8) | Status |
| :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **LC 167** (Two Sum II) | Arrays | 2026-11-25 | ✅ 2026-11-26 | ✅ 2026-12-02 | ⏳ | Locked |
| **LC 283** (Move Zeroes) | Arrays | 2026-11-25 | ✅ 2026-11-26 | ✅ 2026-12-02 | ⏳ | Locked |
| **LC 344** (Reverse String) | Arrays | 2026-11-25 | ✅ 2026-11-26 | ✅ 2026-12-02 | ⏳ | Locked |
| **LC 125** (Valid Palindrome) | Arrays | 2026-11-25 | ✅ 2026-11-26 | ✅ 2026-12-02 | ⏳ | Locked |
| **LC 26** (Remove Duplicates) | Arrays | 2026-11-26 | ✅ 2026-11-27 | ✅ 2026-12-04 | ✅ 2026-12-22 | Permanent |
| **LC 27** (Remove Element) | Arrays | 2026-11-26 | ✅ 2026-11-27 | ✅ 2026-12-04 | ✅ 2026-12-22 | Permanent |
| **LC 977** (Squares Sorted) | Arrays | 2026-11-26 | ✅ 2026-11-27 | ✅ 2026-12-04 | ✅ 2026-12-22 | Permanent |
| **LC 88** (Merge Sorted) | Arrays | 2026-11-27 | ✅ 2026-11-28 | ✅ 2026-12-06 | ✅ 2026-12-21 | Permanent |
| **LC 189** (Rotate Array) | Arrays | 2026-11-27 | ✅ 2026-11-28 | ✅ 2026-12-01 | ✅ 2026-12-05 | Permanent |
| **LC 1752** (Check Sorted & Rotated) | Arrays | 2026-11-28 | ✅ 2026-11-29 | ✅ 2026-12-02 | ✅ 2026-12-06 | Permanent |
| **LC 206** (Reverse LL) | Linked List | 2026-11-20 | ✅ 2026-11-29 | ✅ 2026-12-02 | ✅ 2026-12-06 | Permanent |
| **LC 876** (Middle of LL) | Linked List | 2026-11-20 | ✅ 2026-11-28 | ✅ 2026-12-05 | ✅ 2026-12-08 | Permanent |
| **LC 141** (LL Cycle I) | Linked List | 2026-11-21 | ✅ 2026-11-28 | ✅ 2026-12-05 | ✅ 2026-12-08 | Permanent |
| **LC 142** (LL Cycle II) | Linked List | 2026-11-21 | ✅ 2026-11-28 | ✅ 2026-12-01 | ✅ 2026-12-05 | Permanent |
| **LC 11** (Container Most Water) | Arrays | 2026-11-29 | ✅ 2026-11-30 | ✅ 2026-12-07 | ✅ 2026-12-21 | Permanent |
| **LC 15** (3Sum) | Arrays | 2026-11-29 | ✅ 2026-11-30 | ✅ 2026-12-03 | ✅ 2026-12-07 | Permanent |
| **LC 19** (Remove Nth From End) | Linked List | 2026-11-21 | ✅ 2026-11-30 | ✅ 2026-12-03 | ✅ 2026-12-07 | Permanent |
| **LC 160** (Intersection of LL) | Linked List | 2026-11-22 | ✅ 2026-11-30 | ✅ 2026-12-03 | ✅ 2026-12-07 | Permanent |
| **LC 16** (3Sum Closest) | Arrays | 2026-11-30 | ✅ 2026-12-01 | ✅ 2026-12-04 | ✅ 2026-12-08 | Permanent |
| **LC 18** (4Sum) | Arrays | 2026-12-01 | ✅ 2026-12-01 | ✅ 2026-12-04 | ✅ 2026-12-08 | Permanent |
| **LC 136** (Single Number) | Arrays | 2026-12-01 | ✅ 2026-12-01 | ✅ 2026-12-04 | ✅ 2026-12-08 | Permanent |
| **LC 234** (Palindrome LL) | Linked List | 2026-11-20 | ✅ 2026-12-01 | ✅ 2026-12-04 | ✅ 2026-12-08 | Permanent |
| **LC 75** (Sort Colors) | Arrays | 2026-12-02 | ✅ 2026-12-03 | ✅ 2026-12-06 | ✅ 2026-12-21 | Permanent |
| **LC 82** (Remove Dupes II) | Linked List | 2026-11-18 | ✅ 2026-12-02 | ✅ 2026-12-05 | ⏳ Due | Locked |
| **LC 92** (Reverse LL II) | Linked List | 2026-11-19 | ✅ 2026-12-02 | ✅ 2026-12-05 | ⏳ Due | Locked |
| **LC 42** (Trapping Rain Water) | Arrays | 2026-12-02 | ✅ 2026-12-03 | ✅ 2026-12-06 | ⏳ Due | Locked |
| **LC 259 / GFG** (Triplets Smaller Sum) | Arrays | 2026-12-02 | ✅ 2026-12-03 | ✅ 2026-12-06 | ⏳ Due | Locked |
| **LC 143** (Reorder List) | Linked List | 2026-12-03 | ✅ 2026-12-04 | ✅ 2026-12-07 | ⏳ Due | Locked |
| **LC 725** (Split List in Parts) | Linked List | 2026-12-06 | ✅ 2026-12-07 | ✅ 2026-12-21 | ⏳ | Locked |
| **LC 2816** (Double Number LL) | Linked List | 2026-12-06 | ✅ 2026-12-07 | ⏳ Due | ⏳ | Locked |
| **LC 1047** (Remove Adjacent Dupes) | Stacks | 2026-12-08 | ✅ 2026-12-11 | ✅ 2026-12-17 | ✅ 2026-12-22 | Permanent |
| **LC 20** (Valid Parentheses) | Stacks | 2026-12-08 | ✅ 2026-12-11 | ✅ 2026-12-17 | ✅ 2026-12-22 | Permanent |
| **LC 287** (Find Duplicate Number) | Arrays / Floyd | 2026-12-08 | ✅ 2026-12-11 | ✅ 2026-12-19 | ⏳ | Locked |
| **LC 921** (Min Add Parentheses Valid) | Stacks | 2026-12-09 | ✅ 2026-12-11 | ✅ 2026-12-17 | ⏳ | Locked |
| **LC 32** (Longest Valid Parentheses) | Stacks | 2026-12-17 | ✅ 2026-12-19 | ✅ 2026-12-21 | ⏳ | Locked |
| **LC 71** (Simplify Path) | Stacks | 2026-12-18 | ✅ 2026-12-19 | ✅ 2026-12-21 | ⏳ | Locked |
| **LC 735** (Asteroid Collision) | Stacks | 2026-12-19 | ✅ 2026-12-21 | ⏳ Due | ⏳ | Locked |
