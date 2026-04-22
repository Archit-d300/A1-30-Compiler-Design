# Compiler Design Lab

## TAC → Basic Blocks → CFG → Dominators → Natural Loop Detection

---

## 📌 Overview

This project implements core concepts of **Compiler Design** by taking a Java-like code block as input and generating:

- **Three Address Code (TAC)**
- **Leaders**
- **Basic Blocks**
- **Program Flow Graph (CFG/PFG)**
- **Dominators**
- **Back Edges**
- **Natural Loops**

---

## ⚙️ How to Run

```bash
javac Main.java
java Main
```

---

# 🔹 EXAMPLE 1

## Input

```
Enter number of lines of code:
9
Enter the code:
int i=1;
int sum=0;
while(i<=5){
sum=sum+i;
i=i+1;
}
System.out.println(sum);
i=i+2;
System.out.println(i);
```

---

## Output

### 🔸 THREE ADDRESS CODE

```
========== THREE ADDRESS CODE ==========

1    : i = 1
2    : sum = 0
3    : L1:
4    : if i<=5 False then goto L2
5    : t1 = sum + i
6    : sum = t1
7    : t2 = i + 1
8    : i = t2
9    : goto L1
10   : L2:
11   : print sum
12   : t3 = i + 2
13   : i = t3
14   : print i

========================================
```

---

### 🔸 BASIC BLOCKS

```
B1:
1    : i = 1
2    : sum = 0

B2:
3    : L1:
4    : if i<=5 False then goto L2

B3:
5    : t1 = sum + i
6    : sum = t1
7    : t2 = i + 1
8    : i = t2
9    : goto L1

B4:
10   : L2:

B5:
11   : print sum
12   : t3 = i + 2
13   : i = t3
14   : print i
```

---

### 🔸 CFG

```
B1 -> [2]
B2 -> [4, 3]
B3 -> [2]
B4 -> [5]
B5 -> []
```

---

### 🔸 BACK EDGE

```
B3 -> B2
```

---

### 🔸 NATURAL LOOP

```
{ B2 B3 }
```

---

# 🔹 EXAMPLE 2 (Nested Loop + IF)

## Input

```
Enter number of lines of code:
14
Enter the code:
int i = 1;
int j = 1;
int sum = 0;
while(i <= 4) {
while(j <= i) {
if(j % 2 == 0) {
sum = sum + j;
}
j = j + 1;
}
i = i + 1;
j = 1;
}
System.out.println(sum);
```

---

## Output

### 🔸 THREE ADDRESS CODE

```
========== THREE ADDRESS CODE ==========

1    : i = 1
2    : j = 1
3    : sum = 0
4    : L1:
5    : if i <= 4 False then goto L2
6    : L3:
7    : if j <= i False then goto L4
8    : if j % 2 == 0 False then goto L5
9    : t1 = sum + j
10   : sum = t1
11   : L5:
12   : t2 = j + 1
13   : j = t2
14   : goto L3
15   : L4:
16   : t3 = i + 1
17   : i = t3
18   : j = 1
19   : goto L1
20   : L2:
21   : print sum

========================================
```

---

### 🔸 BASIC BLOCKS

```
B1:
1    : i = 1
2    : j = 1
3    : sum = 0

B2:
4    : L1:
5    : if i <= 4 False then goto L2

B3:
6    : L3:
7    : if j <= i False then goto L4

B4:
8    : if j % 2 == 0 False then goto L5

B5:
9    : t1 = sum + j
10   : sum = t1

B6:
11   : L5:
12   : t2 = j + 1
13   : j = t2
14   : goto L3

B7:
15   : L4:
16   : t3 = i + 1
17   : i = t3
18   : j = 1
19   : goto L1

B8:
20   : L2:
21   : print sum
```

---

### 🔸 CFG

```
B1 -> [2]
B2 -> [8, 3]
B3 -> [7, 4]
B4 -> [6, 5]
B5 -> [6]
B6 -> [3]
B7 -> [2]
B8 -> []
```

---

### 🔸 BACK EDGES

```
B6 -> B3
B7 -> B2
```

---

### 🔸 NATURAL LOOPS

```
Inner Loop  : { B3 B4 B5 B6 }
Outer Loop  : { B2 B3 B4 B5 B6 B7 }
```

---

## 📊 Key Concepts

- **Leader**: First instruction of a basic block
- **Basic Block**: Sequence with single entry & exit
- **CFG**: Flow of control between blocks
- **Dominator**: Node that must be passed to reach another node
- **Back Edge**: Edge pointing to a dominator
- **Natural Loop**: Set of nodes forming a loop

---

## Conclusion

This program successfully demonstrates how high-level code is transformed into intermediate representations and analyzed using compiler techniques such as CFG construction, dominator computation, and loop detection.

---
