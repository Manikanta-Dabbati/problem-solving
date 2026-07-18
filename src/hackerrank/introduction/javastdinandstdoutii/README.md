# Java Stdin and Stdout II

## 📝 Problem

In this challenge, you need to read an integer, a double, and a string from standard input. After reading the values, print them in the specified format.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-stdin-stdout

---

## 💡 Approach

- Create a `Scanner` object to read input.
- Read the integer using `nextInt()`.
- Read the double using `nextDouble()`.
- Call `nextLine()` once to consume the leftover newline character.
- Read the string using `nextLine()`.
- Print the values in the required order and format.
- Close the scanner after use.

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
import java.util.Scanner;

public class JavaStdinAndStdoutII {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int i = scan.nextInt();
        double d = scan.nextDouble();
        scan.nextLine();
        String s = scan.nextLine();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);

        scan.close();
    }
}
```

---

## 📥 Sample Input

```
42
3.1415
Welcome to HackerRank's Java tutorials!
```

---

## 📤 Sample Output

```
String: Welcome to HackerRank's Java tutorials!
Double: 3.1415
Int: 42
```