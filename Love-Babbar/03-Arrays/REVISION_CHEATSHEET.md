# ⚡ Arrays Quick Revision Cheatsheet (FAANG Interview Ready)

> **Purpose:** Har question ko 60 seconds me revise karne ke liye single-page quick reference. Code dobara type karne ki zaroorat nahi hai—sirf **Core Invariant, Pointer Movement aur Edge Cases** dimaag me taaza karo!

---

## 🚦 Revision Priority Buckets (Spaced Repetition)

* 🟢 **Bucket 1 (Muscle Memory - Mahine me 1 baar):**
  * `LC 167` (Two Sum II - Sorted), `LC 344` (Reverse String), `LC 283` (Move Zeroes), `LC 121` (Best Time to Buy/Sell Stock), `LC 75` (Sort Colors / DNF)
* 🟡 **Bucket 2 (Edge Case Care - 15 Din me 1 baar):**
  * `LC 125` (Valid Palindrome), `LC 26` (Remove Duplicates), `LC 977` (Squares of Sorted Array), `LC 27` (Remove Element), `LC 724` (Pivot Index), `LC 268` (Missing Number)
* 🔴 **Bucket 3 (Interview Gold - Har hafte 1 baar pen-paper trace):**
  * `LC 15` (3Sum Duplicate Bypass), `LC 53` (Kadane's Subarray), `LC 11` (Container With Most Water), `LC 56` (Merge Intervals), `LC 48` (Rotate Image 90°), `LC 42` (Trapping Rain Water), `LC 31` (Next Permutation)

---

## 🛠️ The 4 Golden Rules of Arrays (Always Remember)

1. **Rule 1 (The Sorting Prerequisite Rule):**
   * Two Pointers moving inward (`left = 0`, `right = n - 1`) **TABHI KAAM KARTA HAI JAB ARRAY SORTED HO!**
   * Agar array unsorted hai (jaise LC 1), toh Two Pointers kabhi mat lagana—wahan **HashMap** ($\mathcal{O}(N)$) ya **Brute Force** ($\mathcal{O}(N^2)$) chalega.

2. **Rule 2 (Java Memory vs Interview Output Rule):**
   * Java me array hamesha **0-indexed (`0` se `length - 1`)** hota hai.
   * Agar question 1-based indexing maange (jaise LC 167), toh pointer hamesha `0` aur `n - 1` se hi shuru karo, aur **sirf return karte waqt `+ 1` add karo** (`return new int[]{left + 1, right + 1};`).

3. **Rule 3 (In-Place Reader-Writer Rule):**
   * Jab bhi array se elements hatane ya filter karne ho $\mathcal{O}(1)$ space me (jaise Move Zeroes, Remove Duplicates):
   * `writer` pointer ko pichhe rakho, aur `reader` pointer ko daudao. Condition match hone par `nums[writer] = nums[reader]` karke `writer++` karo.

4. **Rule 4 (Matrix 90° Rotation Formula):**
   * Clockwise $90^\circ$ Rotate = **Transpose (Swap `matrix[i][j]` with `matrix[j][i]`) $\rightarrow$ Reverse Each Row**.

---

## 📑 Master Array Questions (1-Minute Flashcards)

---

### 1️⃣ LeetCode 167: Two Sum II - Input Array Is Sorted
* **Pattern:** Opposite-Direction Two Pointers (Convergent)
* **The "Aha!" Invariant:**
  ```java
  int left = 0, right = numbers.length - 1;

  while (left < right) {
      int sum = numbers[left] + numbers[right];

      if (sum == target) {
          return new int[]{left + 1, right + 1}; // 1-based indexing!
      } else if (sum < target) {
          left++;  // Sum chhota hai -> bada number lene ke liye rightwards badho
      } else {
          right--; // Sum bada hai -> chhota number lene ke liye leftwards badho
      }
  }
  return new int[]{-1, -1};
  ```
* **Visual:**
  ```text
  Sorted:  [ 2,    7,    11,   15 ], target = 9
             ↑                  ↑
           left (0)            right (3)  ==> sum = 2 + 15 = 17 (> 9) -> right--

           [ 2,    7,    11,   15 ]
             ↑           ↑
           left (0)     right (2)         ==> sum = 2 + 11 = 13 (> 9) -> right--

           [ 2,    7,    11,   15 ]
             ↑     ↑
           left   right                   ==> sum = 2 + 7 = 9 (== target) -> RETURN [1, 2]!
  ```
* **Interview Trap:** 
  1. Adding indices instead of values (`left + right` instead of `numbers[left] + numbers[right]`).
  2. Forgetting 1-based indexing in return (`{left + 1, right + 1}`).
  3. Inverting the condition (`sum < target` me `right--` kar dena).
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 2️⃣ LeetCode 26: Remove Duplicates from Sorted Array
* **Pattern:** Same-Direction Two Pointers (Reader & Writer / Officer-CM)
* **The "Aha!" Invariant:**
  ```java
  int officer = 0; // Writer pointer (Last settled unique element)

  for (int cm = 1; cm < nums.length; cm++) { // Reader pointer (Scouting forward)
      if (nums[cm] != nums[officer]) {
          officer++;
          nums[officer] = nums[cm]; // Naye unique bande ko line me aage bithao
      }
  }
  return officer + 1; // Total unique elements count
  ```
* **Visual:**
  ```text
  Initial:   [ 1,   1,   2 ]
               ↑    ↑
            officer cm   ==> nums[cm] == nums[officer] (duplicate, cm++ aage badha)

  Next:      [ 1,   1,   2 ]
               ↑         ↑
            officer      cm   ==> nums[cm] != nums[officer] (unique mila!)
                              officer++ karke nums[officer] = nums[cm] likha

  Result:    [ 1,   2,   2 ], return officer + 1 = 2 elements!
  ```
* **Interview Trap:** 
  1. Extra `count` variable rakhna (jabki `officer + 1` hi exact count hota hai).
  2. Modifying `cm` manually inside `while` loop with `continue` (error-prone; `for` loop is cleaner).
  3. Forgetting that question requires **In-Place $\mathcal{O}(1)$ space** modification of `nums`.
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 3️⃣ LeetCode 977: Squares of a Sorted Array
* **Pattern:** Opposite-Direction Two Pointers (Backward Fill from End)
* **The "Aha!" Invariant:**
  ```java
  int left = 0, right = nums.length - 1;
  int k = nums.length - 1; // Sabse bada number aakhri index par bithaenge
  int[] res = new int[nums.length];

  while (left <= right) {
      int leftSq = nums[left] * nums[left];
      int rightSq = nums[right] * nums[right];

      if (leftSq > rightSq) {
          res[k] = leftSq;
          left++;
      } else {
          res[k] = rightSq;
          right--;
      }
      k--;
  }
  return res;
  ```
* **Visual:**
  ```text
  nums = [ -4,   -1,    0,    3,   10 ]
            ↑                        ↑
          left (0)                 right (4)
          leftSq = 16              rightSq = 100

  res:  [  _ ,   _ ,   _ ,   _ ,  100 ]  (res[4] = 100, right--)
  ```
* **Interview Trap:** 
  1. Chhote se bada bharne ke chakkar me alag-alag ArrayLists me split karke merge karna (extra space aur code complex ho jata hai).
  2. Direct square karke `Arrays.sort()` chala dena ($\mathcal{O}(N \log N)$), jabki two-pointer se $\mathcal{O}(N)$ single pass me ho jata hai.
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Auxiliary Space (excluding returned array).

---

### 4️⃣ LeetCode 27: Remove Element
* **Pattern:** Same-Direction Two Pointers (Reader & Writer / Overwrite Filter)
* **The "Aha!" Invariant:**
  ```java
  int officer = 0; // Writer pointer (Where the next accepted element will sit)

  for (int cm = 0; cm < nums.length; cm++) { // Reader pointer
      if (nums[cm] != val) {
          nums[officer] = nums[cm]; // Overwrite unwanted elements
          officer++;
      }
  }
  return officer; // Total valid elements
  ```
* **Visual:**
  ```text
  nums = [ 3,   2,   2,   3 ], val = 3
           ↑
        officer, cm  ==> nums[cm] == 3 (skip, cm++)

         [ 3,   2,   2,   3 ]
           ↑    ↑
        officer cm   ==> nums[cm] == 2 (!= val) -> nums[officer] = 2, officer++

         [ 2,   2,   2,   3 ]
                ↑    ↑
             officer cm   ==> nums[cm] == 2 (!= val) -> nums[officer] = 2, officer++

  Result: nums = [ 2, 2, ... ], return officer = 2!
  ```
* **Interview Trap:** In LC 26 (Remove Duplicates), return was `officer + 1` because `officer` started at 0 with the first element already accepted. In LC 27, `officer` starts at 0 and increments **after** writing, so direct `return officer;` is required!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 5️⃣ LeetCode 283: Move Zeroes
* **Pattern:** Same-Direction Two Pointers (Reader & Writer / Single-Pass Swap)
* **The "Aha!" Invariant:**
  ```java
  int i = 0; // Writer pointer (Where the next non-zero should be placed)

  for (int j = 0; j < nums.length; j++) { // Reader pointer
      if (nums[j] != 0) {
          int temp = nums[i];
          nums[i] = nums[j];
          nums[j] = temp;
          i++; // Non-zero safely placed at i, advance writer
      }
  }
  ```
* **Visual:**
  ```text
  nums = [ 0,   1,   0,   3,  12 ]
           ↑    ↑
           i    j  ==> nums[j] == 1 (!= 0) -> swap(nums[i], nums[j]) -> [1, 0, 0, 3, 12], i++

         [ 1,   0,   0,   3,  12 ]
                ↑         ↑
                i         j  ==> nums[j] == 3 (!= 0) -> swap(nums[i], nums[j]) -> [1, 3, 0, 0, 12], i++

         [ 1,   3,   0,   0,  12 ]
                     ↑         ↑
                     i         j  ==> nums[j] == 12 (!= 0) -> swap -> [1, 3, 12, 0, 0], i++

  Result: [ 1, 3, 12, 0, 0 ] in single pass!
  ```
* **Interview Trap:** Using a separate array (violates $\mathcal{O}(1)$ space constraint) or doing two passes (copying non-zeros then filling zeroes), when single-pass swap solves it in one loop!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 6️⃣ LeetCode 344: Reverse String (or Array)
* **Pattern:** Opposite-Direction Two Pointers (Convergent Swap)
* **The "Aha!" Invariant:**
  ```java
  int left = 0, right = s.length - 1;

  while (left < right) {
      char temp = s[left];
      s[left] = s[right];
      s[right] = temp;
      left++;
      right--;
  }
  ```
* **Visual:**
  ```text
  s = [ 'h',   'e',   'l',   'l',   'o' ]
        ↑                            ↑
      left (0)                     right (4)  ==> swap('h', 'o') -> left++, right--

      [ 'o',   'e',   'l',   'l',   'h' ]
               ↑             ↑
             left (1)      right (3)          ==> swap('e', 'l') -> left++, right--

      [ 'o',   'l',   'l',   'e',   'h' ]
                      ↑
                  left == right (2)           ==> Loop terminates!
  ```
* **Interview Trap:** 
  1. LeetCode passes `char[] s`, so strings in in-place problems are simply arrays!
  2. Confusing string immutability in Java with `char[]`. `String` cannot be modified in-place, but `char[]` can be mutated directly without any extra memory.
  3. Condition should be `while (left < right)`. If you write `left <= right`, it does one redundant self-swap at middle element, but still harmless.
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 7️⃣ LeetCode 125: Valid Palindrome
* **Pattern:** Opposite-Direction Two Pointers (Skip Non-Alphanumeric)
* **The "Aha!" Invariant:**
  ```java
  int left = 0, right = s.length() - 1;

  while (left < right) {
      while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
      while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;

      if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
          return false;
      }
      left++;
      right--;
  }
  return true;
  ```
* **Visual:**
  ```text
  s = "A man, a plan: Panama"
       ↑                   ↑
     left                right   ==> 'A' vs 'a' match -> left++, right--

     Skip spaces & punctuation using inner while(left < right && !Character.isLetterOrDigit(...))
  ```
* **Interview Trap:** 
  1. Creating a filtered string using regex `.replaceAll("[^a-zA-Z0-9]", "")` takes $\mathcal{O}(N)$ extra space! Two pointers does it in $\mathcal{O}(1)$ space.
  2. Forgetting `left < right` inside the inner skipping while-loops (causes index out of bounds for strings like `"   "`).
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 8️⃣ LeetCode 88: Merge Sorted Array
* **Pattern:** Two Pointers (Backward Fill from End)
* **The "Aha!" Invariant:**
  ```java
  int p1 = m - 1;
  int p2 = n - 1;
  int k = m + n - 1; // Or nums1.length - 1

  while (p1 >= 0 && p2 >= 0) {
      if (nums1[p1] > nums2[p2]) {
          nums1[k] = nums1[p1];
          p1--;
      } else {
          nums1[k] = nums2[p2];
          p2--;
      }
      k--;
  }

  // Remaining elements in nums2 (if any)
  while (p2 >= 0) {
      nums1[k] = nums2[p2];
      p2--;
      k--;
  }
  ```
* **Visual:**
  ```text
  nums1 = [ 1,   2,   3,   0,   0,   0 ], m = 3
                      ↑              ↑
                      p1             k
  nums2 = [ 2,   5,   6 ], n = 3
                      ↑
                      p2   ==> 6 > 3 -> nums1[k] = 6, p2--, k--
  ```
* **Interview Trap:** 
  1. Filling from the front (`0` index) overwrites unread elements in `nums1`. Filling from the back (`k = m + n - 1`) is safe because the end of `nums1` is empty zeroes!
  2. Forgetting to copy remaining elements of `nums2` (`while (p2 >= 0)`).
  3. You DO NOT need to copy remaining elements of `nums1` because they are already in their correct places!
* **Complexity:** $\mathcal{O}(m + n)$ Time, $\mathcal{O}(1)$ Space.

---

### 9️⃣ LeetCode 189: Rotate Array
* **Pattern:** In-Place Array Reversal (3-Step Reverse Trick)
* **The "Aha!" Invariant:**
  ```java
  k = k % nums.length; // Essential to avoid ArrayIndexOutOfBounds!

  reverse(nums, 0, nums.length - 1); // 1. Reverse entire array
  reverse(nums, 0, k - 1);           // 2. Reverse first k elements
  reverse(nums, k, nums.length - 1); // 3. Reverse remaining n - k elements

  // Standard two-pointer reverse helper
  void reverse(int[] nums, int left, int right) {
      while (left < right) {
          int temp = nums[left];
          nums[left] = nums[right];
          nums[right] = temp;
          left++;
          right--;
      }
  }
  ```
* **Visual:**
  ```text
  nums = [ 1, 2, 3, 4, 5, 6, 7 ], k = 3
  1. Reverse all:       [ 7, 6, 5, 4, 3, 2, 1 ]
  2. Reverse first k:   [ 5, 6, 7, 4, 3, 2, 1 ]
  3. Reverse remaining: [ 5, 6, 7, 1, 2, 3, 4 ] ✅
  ```
* **Interview Trap:** 
  1. Forgetting `k = k % nums.length;` causes `ArrayIndexOutOfBoundsException` when `k >= nums.length`!
  2. Creating an extra $\mathcal{O}(N)$ array instead of doing it in-place using the 3-step reversal.
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 🔟 LeetCode 1752: Check if Array Is Sorted and Rotated
* **Pattern:** Cyclic Invariant / Count Drops (Giraawat)
* **The "Aha!" Invariant:**
  ```java
  int count = 0;
  int n = nums.length;

  // 1. Count drops in adjacent elements
  for (int i = 0; i < n - 1; i++) {
      if (nums[i] > nums[i + 1]) {
          count++;
      }
  }

  // 2. Circular wrap-around: check last vs first
  if (nums[n - 1] > nums[0]) {
      count++;
  }

  return count <= 1; // Valid if drops <= 1 (0 drops = sorted, 1 drop = rotated)
  ```
* **Visual:**
  ```text
  Rotated: [ 3, 4, 5,   1, 2 ]
           3 < 4 (OK)
           4 < 5 (OK)
           5 > 1 (DROP #1) 🚨
           1 < 2 (OK)
           2 < 3 (Last vs First: OK)
  Total drops = 1 <= 1 -> true!
  ```
* **Interview Trap:** 
  1. Forgetting to compare the last element `nums[n - 1]` with the first element `nums[0]`. Without this, `[2, 1, 3, 4]` wrongly returns `true`!
  2. Checking `count == 1` instead of `count <= 1`. An already sorted array like `[1, 2, 3]` or duplicate array `[1, 1, 1]` has `count = 0` or `1`, so `count <= 1` is essential!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 1️⃣1️⃣ LeetCode 11: Container With Most Water
* **Pattern:** Opposite-Direction Two Pointers (Greedy Area Maximization)
* **The "Aha!" Invariant:**
  ```java
  int left = 0, right = height.length - 1;
  int maxWater = 0;

  while (left < right) {
      int width = right - left;
      int h = Math.min(height[left], height[right]);
      maxWater = Math.max(maxWater, width * h);

      if (height[left] < height[right]) {
          left++;  // Move the shorter wall inward to look for a taller one
      } else {
          right--;
      }
  }
  return maxWater;
  ```
* **Visual:**
  ```text
  height = [ 1, 8, 6, 2, 5, 4, 8, 3, 7 ]
             ↑                       ↑
            left (0)               right (8)
  width = 8 - 0 = 8, h = min(1, 7) = 1 ==> area = 8 * 1 = 8
  height[left] (1) < height[right] (7) -> left++ (discard smaller wall)
  ```
* **Interview Trap:** 
  1. Using brute force $\mathcal{O}(N^2)$ with two nested loops leads to Time Limit Exceeded (TLE) when $N = 10^5$.
  2. Moving the taller wall instead of the shorter wall. Moving the taller wall guarantees that width decreases while height is STILL bottlenecked by the shorter wall, so area can NEVER increase!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space.

---

### 1️⃣2️⃣ LeetCode 15: 3Sum
* **Pattern:** Two Pointers (Fix One + Inward Two Pointers)
* **The "Aha!" Invariant:**
  ```java
  Arrays.sort(nums);
  List<List<Integer>> ans = new ArrayList<>();

  for (int i = 0; i < nums.length - 2; i++) {
      if (i > 0 && nums[i] == nums[i - 1]) continue; // Skip duplicate i

      int left = i + 1, right = nums.length - 1;
      while (left < right) {
          int sum = nums[i] + nums[left] + nums[right];
          if (sum == 0) {
              ans.add(Arrays.asList(nums[i], nums[left], nums[right]));
              left++;
              right--;
              while (left < right && nums[left] == nums[left - 1]) left++;   // Skip duplicate left
              while (left < right && nums[right] == nums[right + 1]) right--; // Skip duplicate right
          } else if (sum < 0) {
              left++;
          } else {
              right--;
          }
      }
  }
  return ans;
  ```
* **Visual:**
  ```text
  nums = [ -4, -1, -1, 0, 1, 2 ]  (Sorted)
            ↑   ↑           ↑
            i  left       right  ==> fix i, Two Sum for (target = -nums[i])
  ```
* **Interview Trap:** 
  1. Using a `HashSet<List<Integer>>` to filter duplicates takes $\mathcal{O}(N)$ extra space and slows down the solution. In-place skipping with `while` loops is the FAANG gold standard!
  2. Forgetting to advance pointers `left++` and `right--` before checking `nums[left] == nums[left - 1]`.
* **Complexity:** $\mathcal{O}(N^2)$ Time, $\mathcal{O}(1)$ Auxiliary Space (excluding returned result).

---

### 1️⃣3️⃣ LeetCode 16: 3Sum Closest
* **Pattern:** Two Pointers (Fix One + Inward Min Difference Search)
* **The "Aha!" Invariant:**
  ```java
  Arrays.sort(nums);
  int minDiff = Integer.MAX_VALUE;
  int closestSum = 0;

  for (int i = 0; i < nums.length - 2; i++) {
      int left = i + 1, right = nums.length - 1;
      while (left < right) {
          int sum = nums[i] + nums[left] + nums[right];
          int diff = Math.abs(sum - target);
          
          if (diff < minDiff) {
              minDiff = diff;
              closestSum = sum;
          }
          
          if (sum < target) {
              left++;
          } else if (sum > target) {
              right--;
          } else {
              return sum; // Exact match: difference is 0!
          }
      }
  }
  return closestSum;
  ```
* **Visual:**
  ```text
  nums = [ -4, -1, 1, 2 ],  target = 1  (Sorted)
            ↑   ↑     ↑
            i  left  right  ==> track minDiff = |sum - target|, move pointers inward
  ```
* **Interview Trap:** 
  1. Forgetting to return `sum` immediately when `sum == target` (early exit).
  2. Storing difference instead of actual `sum` — question asks to return the closest *sum*, not the distance!
* **Complexity:** $\mathcal{O}(N^2)$ Time, $\mathcal{O}(1)$ Auxiliary Space.

---

### 1️⃣4️⃣ LeetCode 18: 4Sum
* **Pattern:** Two Pointers (Fix Two Indices $i$ & $j$ + Inward Two Pointers)
* **The "Aha!" Invariant:**
  ```java
  Arrays.sort(nums);
  List<List<Integer>> ans = new ArrayList<>();
  int n = nums.length;

  for (int i = 0; i < n - 3; i++) {
      if (i > 0 && nums[i] == nums[i - 1]) continue; // Skip duplicate i

      for (int j = i + 1; j < n - 2; j++) {
          if (j > i + 1 && nums[j] == nums[j - 1]) continue; // Skip duplicate j

          int left = j + 1, right = n - 1;
          while (left < right) {
              long sum = (long) nums[i] + nums[j] + nums[left] + nums[right]; // Long cast prevents overflow!

              if (sum == target) {
                  ans.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                  left++;
                  right--;
                  while (left < right && nums[left] == nums[left - 1]) left++;   // Skip duplicate left
                  while (left < right && nums[right] == nums[right + 1]) right--; // Skip duplicate right
              } else if (sum < target) {
                  left++;
              } else {
                  right--;
              }
          }
      }
  }
  return ans;
  ```
* **Visual:**
  ```text
  nums = [ 1, 0, -1, 0, -2, 2 ], target = 0
  Sorted: [ -2,  -1,   0,   0,   1,   2 ]
             ↑    ↑    ↑              ↑
             i    j   left          right  ==> sum = -2 + (-1) + 0 + 2 = -1 (< 0) -> left++
  ```
* **Interview Trap:** 
  1. **32-Bit Integer Overflow:** $(10^9 + 10^9 + 10^9 + 10^9)$ will wrap around in `int`. Explicit `(long)` cast on first operand is mandatory!
  2. **Duplicate Handling on `j`:** Checking `j > 0` instead of `j > i + 1`. The first occurrence after `i` must always be considered!
  3. **Using HashSet:** Using `HashSet<List<Integer>>` wastes space and gives poor interview impression; in-place skipping is $\mathcal{O}(1)$ auxiliary space.
* **Complexity:** $\mathcal{O}(N^3)$ Time, $\mathcal{O}(1)$ Auxiliary Space (excluding returned list).

---

### 1️⃣5️⃣ LeetCode 136: Single Number
* **Pattern:** Bit Manipulation (XOR Self-Cancellation Invariant)
* **The "Aha!" Invariant:**
  ```java
  int ans = 0;
  for (int num : nums) {
      ans ^= num; // a ^ a = 0 and a ^ 0 = a
  }
  return ans;
  ```
* **Visual:**
  ```text
  nums = [ 4, 1, 2, 1, 2 ]
  ans  = 0 ^ 4 ^ 1 ^ 2 ^ 1 ^ 2
       = 4 ^ (1 ^ 1) ^ (2 ^ 2)
       = 4 ^ 0 ^ 0
       = 4
  ```
* **Interview Trap:** 
  1. Typo `ans = ans ^ ans` instead of `ans = ans ^ num` (which always gives 0!).
  2. Trying to use HashMap or HashSet which takes $\mathcal{O}(N)$ extra space, violating the $\mathcal{O}(1)$ space requirement.
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Auxiliary Space.

---

### 1️⃣6️⃣ LeetCode 75: Sort Colors
* **Pattern:** Counting (2-Pass) & Dutch National Flag Algorithm (1-Pass, 3 Pointers)
* **The "Aha!" Invariant:**
  * **Method 1 (Counting — 2 Passes):** Count `zeros`, `ones`, `twos` and overwrite array in order.
  * **Method 2 (DNF — 1 Pass Interview Gold):**
    ```java
    int low = 0, mid = 0, high = nums.length - 1;
    while (mid <= high) {
        if (nums[mid] == 0) {
            swap(nums, low++, mid++); // 0 goes to left zone
        } else if (nums[mid] == 1) {
            mid++;                    // 1 stays in middle
        } else {
            swap(nums, mid, high--);  // 2 goes to right zone (DO NOT mid++!)
        }
    }
    ```
* **Visual (DNF Zones):**
  ```text
  [ 0, 0, ... | 1, 1, ... |  ?  ?  ?  | 2, 2, ... ]
    0..low-1    low..mid-1  mid..high   high+1..n-1
  ```
* **Interview Trap:**
  1. Doing `mid++` when `nums[mid] == 2`! The element swapped from `high` is unscanned, so `mid` must stay to inspect it.
  2. Forgetting `low++` and `mid++` after swapping `0` (causes infinite loop).
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Auxiliary Space.

---

### 1️⃣7️⃣ LeetCode 42: Trapping Rain Water
* **Pattern:** Prefix-Suffix Boundaries (3-Brick Method) & Two-Pointer Bottleneck ($\mathcal{O}(1)$ Space)
* **The "Aha!" Invariant:**
  $$\text{Water}[i] = \min(\text{leftMax}[i], \text{rightMax}[i]) - \text{height}[i]$$
  * **3-Brick Approach ($\mathcal{O}(N)$ Space — Easy & Clear):**
    1. `leftMax[i] = Math.max(leftMax[i - 1], height[i])`
    2. `rightMax[i] = Math.max(rightMax[i + 1], height[i])`
    3. `water += Math.min(leftMax[i], rightMax[i]) - height[i]`
  * **Two-Pointer Optimal ($\mathcal{O}(1)$ Space — Interview Gold):**
    ```java
    int left = 0, right = height.length - 1;
    int leftMax = 0, rightMax = 0, water = 0;

    while (left < right) {
        if (height[left] <= height[right]) {
            leftMax = Math.max(leftMax, height[left]);
            water += leftMax - height[left++];
        } else {
            rightMax = Math.max(rightMax, height[right]);
            water += rightMax - height[right--];
        }
    }
    return water;
    ```
* **Visual:**
  ```text
  height   = [ 3, 0, 2, 0, 4 ]
  leftMax  = [ 3, 3, 3, 3, 4 ]
  rightMax = [ 4, 4, 4, 4, 4 ]
  water    = [ 0, 3, 1, 3, 0 ]  ==> Total = 7
  ```
* **Interview Trap:**
  1. Confusing LC 11 (Container With Most Water: 2 walls only, `width * min`) with LC 42 (Trapping Rain Water: per-bar water above every bar using `leftMax` and `rightMax`).
  2. In Two Pointers, forgetting that `height[left] <= height[right]` guarantees a tall-enough right wall exists, making `leftMax` the true bottleneck!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Space (Prefix/Suffix) or $\mathcal{O}(1)$ Space (Two Pointers).

---

### 1️⃣8️⃣ GFG / LeetCode 259: Triplets with Smaller Sum
* **Pattern:** Two Pointers (Sorted Count Accumulation — `right - left` Trick)
* **The "Aha!" Invariant:**
  ```java
  Arrays.sort(arr);
  long count = 0;

  for (int i = 0; i < n - 2; i++) {
      int left = i + 1, right = n - 1;
      while (left < right) {
          long currSum = arr[i] + arr[left] + arr[right];
          if (currSum < sum) {
              // Agar right ke saath sum < target hai, toh left+1 .. right sab valid hain!
              count += (right - left);
              left++;
          } else {
              right--;
          }
      }
  }
  return count;
  ```
* **Visual:**
  ```text
  Sorted: [ -2,  0,  1,  3 ], target = 2
             ↑   ↑       ↑
             i  left   right  ==> sum = -2 + 0 + 3 = 1 (< 2)
  Valid pairs with (-2, 0): (0, 3) and (0, 1) -> count += (3 - 1) = 2! Then left++!
  ```
* **Interview Trap:**
  1. Doing `count++` instead of `count += (right - left)` — misses all intermediate pairs between `left` and `right` and gives wrong count!
  2. Using `int` instead of `long` on GFG (GFG signature expects `long countTriplets(int n, int sum, long arr[])`).
* **Complexity:** $\mathcal{O}(N^2)$ Time, $\mathcal{O}(1)$ Auxiliary Space.

---

### 1️⃣9️⃣ LeetCode 287: Find the Duplicate Number
* **Pattern:** Floyd's Cycle Detection (`LC 142` Disguised on Array Indices!)
* **The "Aha!" Invariant:**
  ```java
  int slow = 0, fast = 0;
  while (true) {
      slow = nums[slow];
      fast = nums[nums[fast]]; // 2 jumps = fast.next.next
      if (slow == fast) {
          slow = 0;
          while (slow != fast) {
              slow = nums[slow];
              fast = nums[fast];
          }
          return slow;
      }
  }
  ```
* **Visual (`[1, 3, 4, 2, 2]`):**
  ```text
  0 -> 1 -> 3 -> 2 -> 4
                 ^____|   (Cycle entry = 2 = Duplicate!)
  ```
* **Interview Trap:**
  1. Putting `return -1;` inside `while (true)` (exits on step 1) OR after `while (true)` (Java compile error: `unreachable statement`).
  2. Modifying the array (sorting/negative marking) or using a `HashSet` violates the $\mathcal{O}(1)$ space + read-only array constraint!
* **Complexity:** $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Auxiliary Space.

---
