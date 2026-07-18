# Java Loops II

## 📝 Problem

Given `q` queries, each query consists of three integers `a`, `b`, and `n`.

For each query, print the first `n` terms of the following series:

```
a + 2⁰ × b
a + 2⁰ × b + 2¹ × b
a + 2⁰ × b + 2¹ × b + 2² × b
...
```

Each term should be separated by a space.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-loops

---

## 💡 Approach

- Read the number of test cases `t`.
- For each test case:
    - Read `a`, `b`, and `n`.
    - Initialize `sum` with `a`.
    - Use a loop to generate each term of the series.
    - In every iteration, add `2ʲ × b` to `sum`.
    - Print the updated sum.
- Print a new line after each test case.
- Close the scanner.

---

## ⏱️ Time Complexity

```
O(t × n)
```

where:
- `t` = number of test cases
- `n` = number of terms in the series

---

## 💾 Space Complexity

```
O(1)
```

---

## 💻 Solution

```java
import java.util.*;

public class JavaLoopsII {

    public static void main(String[] argh) {
        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++) {
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            int sum = a;

            for (int j = 0; j < n; j++) {
                sum += ((int) Math.pow(2, j)) * b;
                System.out.print(sum + " ");
            }

            System.out.println();
        }

        in.close();
    }
}
```

---

## 📥 Sample Input

```
2
0 2 10
5 3 5
```

---

## 📤 Sample Output

```
2 6 14 30 62 126 254 510 1022 2046
8 14 26 50 98
```