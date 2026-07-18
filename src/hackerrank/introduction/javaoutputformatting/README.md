# Java Output Formatting

## 📝 Problem

In this challenge, you are given three lines of input. Each line contains a string and an integer. Your task is to print them in a formatted way where:

- The string is left-justified using a width of **15** characters.
- The integer is displayed using **3 digits**, padded with leading zeros if necessary.
- Print separator lines before and after the formatted output.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-output-formatting

---

## 💡 Approach

- Read the string and integer using a `Scanner`.
- Print the opening separator line.
- Use `System.out.printf()` with the format specifier:
    - `%-15s` → Left-justify the string in a field of width 15.
    - `%03d` → Print the integer with at least 3 digits, padding with leading zeros.
    - `%n` → Print a new line.
- Repeat for all three input lines.
- Print the closing separator line.
- Close the scanner.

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

public class JavaOutputFormatting {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("================================");

        for (int i = 0; i < 3; i++) {
            String s1 = sc.next();
            int x = sc.nextInt();

            System.out.printf("%-15s%03d%n", s1, x);
        }

        System.out.println("================================");

        sc.close();
    }
}
```

---

## 📥 Sample Input

```
java 100
cpp 65
python 50
```

---

## 📤 Sample Output

```
================================
java           100
cpp            065
python         050
================================
```