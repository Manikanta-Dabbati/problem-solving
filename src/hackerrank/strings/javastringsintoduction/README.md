# Java Strings Introduction

## 📝 Problem

Given two strings `A` and `B`:

1. Print the sum of their lengths.
2. Determine if `A` is lexicographically larger than `B`.
3. Capitalize the first letter of each string and print them separated by a space.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-strings-introduction

---

## 💡 Approach (My Solution)

- Read the two input strings using a `Scanner`.
- Print the sum of their lengths.
- Compare the strings character by character to determine their lexicographical order.
- Capitalize the first letter of each string manually using ASCII manipulation.
- Print the modified strings separated by a space.

---

## 🚀 Optimal Approach

Java provides built-in methods that simplify the solution:

- Use `compareTo()` to compare strings lexicographically.
- Use `substring()` and `toUpperCase()` to capitalize the first letter.
- This approach is shorter, cleaner, and easier to understand.

### Optimal Code Snippet

```java
System.out.println(A.length() + B.length());

System.out.println(A.compareTo(B) > 0 ? "Yes" : "No");

A = A.substring(0, 1).toUpperCase() + A.substring(1);
B = B.substring(0, 1).toUpperCase() + B.substring(1);

System.out.println(A + " " + B);
```

---

## ⏱️ Time Complexity

### My Solution

```
O(n)
```

### Optimal Solution

```
O(n)
```

---

## 💾 Space Complexity

### My Solution

```
O(n)
```

### Optimal Solution

```
O(n)
```

---

## 💻 My Solution

```java
import java.io.*;
import java.util.*;

public class JavaStringsIntroduction {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String A = sc.next();
        String B = sc.next();

        System.out.println(A.length() + B.length());

        int minLength;

        if (B.length() > A.length()) {
            minLength = A.length();
        } else {
            minLength = B.length();
        }

        boolean isPrinted = false;

        for (int i = 0; i < minLength; i++) {
            if (A.charAt(i) > B.charAt(i)) {
                System.out.println("Yes");
                isPrinted = true;
                break;
            } else if (A.charAt(i) < B.charAt(i)) {
                System.out.println("No");
                isPrinted = true;
                break;
            }
        }

        if (!isPrinted) {
            if (A.length() > B.length()) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }

        String newString1 = "" + (char) ((int) A.charAt(0) - 32);
        String newString2 = "" + (char) ((int) B.charAt(0) - 32);

        for (int i = 1; i < A.length(); i++) {
            newString1 += A.charAt(i);
        }

        for (int i = 1; i < B.length(); i++) {
            newString2 += B.charAt(i);
        }

        System.out.print(newString1 + " " + newString2);

        sc.close();
    }
}
```

---

## 📥 Sample Input

```
hello
java
```

---

## 📤 Sample Output

```
9
No
Hello Java
```

---

## 📝 Key Learnings

- `String.compareTo()` is the standard way to compare strings lexicographically.
- `substring()` extracts a portion of a string.
- `toUpperCase()` converts characters to uppercase.
- Strings in Java are immutable, so operations like `substring()` and `toUpperCase()` return new strings.
- Manual ASCII manipulation is useful for understanding character encoding but built-in methods are generally preferred for readability and maintainability.