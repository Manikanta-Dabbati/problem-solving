# Java Stdin and Stdout I

## 📝 Problem

In this challenge, you need to read **three integers** from standard input and print each integer on a new line.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-stdin-and-stdout-1

---

## 💡 Approach

- Create a `Scanner` object to read input from the console.
- Read three integers using `nextInt()`.
- Print each integer on a separate line using `System.out.println()`.
- Close the scanner after use to prevent resource leaks.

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
import java.util.*;

public class JavaStdinAndStdoutI {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        scan.close();
    }
}
```

---

## 📥 Sample Input

```
42
100
125
```

---

## 📤 Sample Output

```
42
100
125
```