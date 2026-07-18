# Java End-of-file

## 📝 Problem

Read input from standard input until the end of the file (EOF) is reached. For each line of input, print the line number followed by the line itself.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-end-of-file

---

## 💡 Approach

- Create a `Scanner` object to read input.
- Initialize a counter starting from `1`.
- Use `scanner.hasNext()` to check if more input is available.
- Read each line using `nextLine()`.
- Print the line number followed by the input line.
- Increment the counter after each iteration.
- Close the scanner.

---

## ⏱️ Time Complexity

```
O(n)
```

where `n` is the number of input lines.

---

## 💾 Space Complexity

```
O(1)
```

---

## 💻 Solution

```java
import java.io.*;
import java.util.*;

public class JavaEndOfFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int i = 1;

        while (scanner.hasNext()) {
            String input = scanner.nextLine();
            System.out.println(i++ + " " + input);
        }

        scanner.close();
    }
}
```

---

## 📥 Sample Input

```
Hello world
I am a file
Read me until end-of-file.
```

---

## 📤 Sample Output

```
1 Hello world
2 I am a file
3 Read me until end-of-file.
```