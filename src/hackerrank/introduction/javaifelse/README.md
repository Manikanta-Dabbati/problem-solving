# Java If-Else

## 📝 Problem

Given an integer `N`, perform the following conditional actions:

- If `N` is odd, print `Weird`.
- If `N` is even and in the inclusive range of `2` to `5`, print `Not Weird`.
- If `N` is even and in the inclusive range of `6` to `20`, print `Weird`.
- If `N` is even and greater than `20`, print `Not Weird`.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-if-else

---

## 💡 Approach

- Read the integer `N` using `Scanner`.
- Check whether `N` is odd or even.
- Apply the given conditions using `if-else` statements.
- Print the corresponding output.

---

## ⏱️ Time Complexity

```
O(1)
```

---

## 💾 Space Complexity

```
O(1)
```

---

## 💻 Solution

```java
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class JavaIfElse {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int N = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        if (N % 2 == 0) {
            if (N >= 2 && N <= 5) {
                System.out.print("Not Weird");
            } else if (N >= 6 && N <= 20) {
                System.out.print("Weird");
            } else if (N > 20) {
                System.out.print("Not Weird");
            }
        } else {
            System.out.print("Weird");
        }

        scanner.close();
    }
}
```

---

## 📥 Sample Input

```
3
```

---

## 📤 Sample Output

```
Weird
```