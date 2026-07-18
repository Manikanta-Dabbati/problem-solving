# Java Loops I

## 📝 Problem

Given an integer `N`, print its multiplication table from **1 to 10** in the following format:

```
N x i = result
```

where `i` ranges from `1` to `10`.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-loops-i

---

## 💡 Approach

- Read the integer `N`.
- Use a `for` loop to iterate from `1` to `10`.
- For each iteration, calculate `N × i`.
- Print the multiplication table in the required format.
- Close the `BufferedReader`.

---

## ⏱️ Time Complexity

```
O(1)
```

> The loop always runs exactly **10** times.

---

## 💾 Space Complexity

```
O(1)
```

---

## 💻 Solution

```java
import java.io.*;

public class JavaLoopsI {

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(bufferedReader.readLine().trim());

        for (int i = 1; i <= 10; i++) {
            System.out.println(N + " x " + i + " = " + N * i);
        }

        bufferedReader.close();
    }
}
```

---

## 📥 Sample Input

```
2
```

---

## 📤 Sample Output

```
2 x 1 = 2
2 x 2 = 4
2 x 3 = 6
2 x 4 = 8
2 x 5 = 10
2 x 6 = 12
2 x 7 = 14
2 x 8 = 16
2 x 9 = 18
2 x 10 = 20
```