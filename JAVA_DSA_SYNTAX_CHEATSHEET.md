# ⚡ Java DSA Syntax Cheatsheet (One-Page Quick Reference)

> **Purpose:** C/C++ se Java shift hone par syntax confusion khatam karne ke liye — poore DSA interviews ke **95% questions** sirf inhi 7 Data Structures & conversions se solve ho jaate hain!

---

## 🔑 1. Sabse Bada Confusion Killer (`length` vs `size`)

| Data Type | Size / Length kaise milegi? | Element access |
| :--- | :--- | :--- |
| `int[] arr` (Array) | `arr.length` *(bina `()`)* | `arr[i]` |
| `String s` | `s.length()` *(with `()`)* | `s.charAt(i)` |
| Collections (`Stack, List, Map, Set, Queue, PQ`) | `.size()` *(hamesha `.size()`)* | `.get(i)` / `.peek()` |

---

## 🧱 2. Top 7 Java Data Structures (LeetCode Ready)

### 1️⃣ `String` & `StringBuilder`
*(Java me `String` immutable hoti hai — modify ya append karne ke liye `StringBuilder` use karo)*
```java
s.length();               // lambai
s.charAt(i);              // i-th character (arr[i] nahi!)
s.toCharArray();          // char[] banana ho toh
s.substring(l, r);        // index l se r-1 tak

StringBuilder sb = new StringBuilder();
sb.append('a');                           // end me jodo
sb.append("abc");                         // string jodo
sb.deleteCharAt(sb.length() - 1);         // last char hatao (stack pop jaisa!)
sb.reverse();                             // poori string ulta karo
String ans = sb.toString();               // String me convert
```

### 2️⃣ `ArrayList<Integer>` (Dynamic Array — C++ `vector` jaisa)
```java
List<Integer> list = new ArrayList<>();
list.add(10);                     // push_back
list.get(0);                      // list[0]
list.set(0, 99);                  // update index 0
list.remove(list.size() - 1);     // pop_back
list.size();                      // size
```

### 3️⃣ `Stack<Character>` / `Stack<Integer>` *(LIFO)*
```java
Stack<Character> st = new Stack<>();
st.push('a');       // upar daalo
st.pop();           // upar se hatao (aur value return karta hai)
st.peek();          // upar wala dekho (C++ me .top() hota hai, Java me .peek()!)
st.isEmpty();       // khali check
st.size();
```

### 4️⃣ `Queue<Integer>` *(FIFO — BFS me sabse zyada use)*
```java
Queue<Integer> q = new LinkedList<>();
q.offer(10);        // peeche daalo
q.poll();           // aage se nikalo (safe: empty par null deta hai)
q.peek();           // aage wala dekho
q.isEmpty();
```

### 5️⃣ `HashMap<Integer, Integer>` *(Frequency / Lookup — $\mathcal{O}(1)$)*
```java
Map<Integer, Integer> map = new HashMap<>();
map.put(k, v);                                // insert / update
map.put(k, map.getOrDefault(k, 0) + 1);       // frequency count trick!
map.containsKey(k);                           // key hai ya nahi?
map.get(k);                                   // value nikalo
map.remove(k);                                // delete key

for (int key : map.keySet()) { ... }          // saari keys par loop
```

### 6️⃣ `HashSet<Integer>` *(Unique Elements / Fast Check — $\mathcal{O}(1)$)*
```java
Set<Integer> set = new HashSet<>();
set.add(10);
set.contains(10);
set.remove(10);
```

### 7️⃣ `PriorityQueue<Integer>` *(Heap — Top K Problems)*
```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // Chhota pehle
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // Bada pehle

pq.offer(10);   pq.poll();   pq.peek();   pq.isEmpty();
```

---

## ⚙️ 3. Essential Daily Helpers (Sorting, Math, Conversions)

```java
// Sorting
Arrays.sort(arr);                    // int[] sort
Collections.sort(list);              // ArrayList sort
Arrays.sort(intervals, (a, b) -> a[0] - b[0]); // 2D array sort by 1st col

// Char <-> Int & Digit checks
int digit = ch - '0';                // '7' -> 7
int alphaIdx = ch - 'a';             // 'c' -> 2 (0-based)
Character.isDigit(ch);
Character.isLetterOrDigit(ch);       // Valid Palindrome (LC 125)
Character.toLowerCase(ch);

// String <-> Int
int num = Integer.parseInt("123");
String str = String.valueOf(123);

// Limits & Math
Integer.MAX_VALUE;   Integer.MIN_VALUE;
Math.max(a, b);      Math.min(a, b);      Math.abs(a - b);
```

---

## 🧠 2-Minute Daily Drill
Roz subah 15-min revision ke saath **sirf us topic ke 4–5 lines** scan karo jo abhi chal raha hai *(e.g. abhi `#1 StringBuilder` + `#3 Stack`)*. 1 hafte me automatic muscle memory ban jaayegi!
