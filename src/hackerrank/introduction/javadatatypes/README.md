# Java Datatypes

## 📝 Problem

Given an integer, determine which primitive data types (`byte`, `short`, `int`, or `long`) can store it.

If the number cannot fit into a `long`, print that it can't be fitted anywhere.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-datatypes

---

## 💡 Approach

- Read the number of test cases.
- For each test case:
    - Attempt to read the value as a `long`.
    - Compare the value against the ranges of Java primitive integer data types.
    - Print every data type that can accommodate the value.
- If the input exceeds the range of `long`, catch the exception and print that it cannot be fitted anywhere.

---

## ⏱️ Time Complexity

```
O(t)
```

where `t` is the number of test cases.

---

## 💾 Space Complexity

```
O(1)
```

---

## 💻 Solution

```java
import java.util.*;

public class JavaDatatypes {

    public static void main(String[] argh) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {

            try {
                long x = sc.nextLong();
                System.out.println(x + " can be fitted in:");

                if (x >= -128 && x <= 127) {
                    System.out.println("* byte");
                    System.out.println("* short");
                    System.out.println("* int");
                    System.out.println("* long");
                } else if (x >= -32768 && x <= 32767) {
                    System.out.println("* short");
                    System.out.println("* int");
                    System.out.println("* long");
                } else if (x >= -2147483648L && x <= 2147483647L) {
                    System.out.println("* int");
                    System.out.println("* long");
                } else {
                    System.out.println("* long");
                }

            } catch (Exception e) {
                System.out.println(sc.next() + " can't be fitted anywhere.");
            }
        }

        sc.close();
    }
}
```

---

## 📥 Sample Input

```
5
-150
150000
1500000000
213333333333333333333333333333333333
-100000000000000
```

---

## 📤 Sample Output

```
-150 can be fitted in:
* short
* int
* long
150000 can be fitted in:
* int
* long
1500000000 can be fitted in:
* int
* long
213333333333333333333333333333333333 can't be fitted anywhere.
-100000000000000 can be fitted in:
* long
```