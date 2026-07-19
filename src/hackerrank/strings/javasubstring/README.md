# Java Substring

## 📝 Problem

Given a string `S` and two integers `start` and `end`, print the substring of `S` starting at index `start` and ending just before index `end`.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-substring

---

## 💡 Approach (My Solution)

- Read the input string and the start and end indices.
- Traverse the string from `start` to `end - 1`.
- Print each character one by one using `charAt()`.

---

## 🚀 Optimal Approach

Java provides the built-in `substring()` method to extract a portion of a string directly.

### Optimal Code Snippet

```java
System.out.println(S.substring(start, end));
```

This approach is cleaner, easier to read, and is the standard way to extract substrings in Java.

---

## ⏱️ Time Complexity

### My Solution

```
O(n)
```

where `n = end - start`.

### Optimal Solution

```
O(n)
```

---

## 💾 Space Complexity

### My Solution

```
O(1)
```

### Optimal Solution

```
O(n)
```

> The `substring()` method creates a new string containing the extracted characters.

---

## 💻 My Solution

```java
import java.util.*;

public class JavaSubstring {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String S = in.next();
        int start = in.nextInt();
        int end = in.nextInt();

        for (int i = start; i < end; i++) {
            System.out.print(S.charAt(i));
        }

        in.close();
    }
}
```

---

## 📥 Sample Input

```
Helloworld
3
7
```

---

## 📤 Sample Output

```
lowo
```

---

## 📝 Key Learnings

- Strings are indexed starting from **0**.
- The `substring(start, end)` method includes the character at `start` but excludes the character at `end`.
- `charAt(index)` accesses a single character at a given index.
- Using the built-in `substring()` method is the preferred and more readable approach for extracting substrings.