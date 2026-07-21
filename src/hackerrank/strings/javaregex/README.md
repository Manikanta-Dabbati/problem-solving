# Java Regex

## 📝 Problem

Write a regular expression that matches a valid IPv4 address.

A valid IPv4 address consists of four numbers separated by dots (`.`).

Each number:

- Must be between **0** and **255**
- May contain leading zeros
- Must not contain more than three digits

Print:

- `true` if the input is a valid IPv4 address.
- `false` otherwise.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-regex

---

## 💡 Approach (My Solution)

- Create a regex for a single valid IP segment (0–255).
- Combine four such segments using escaped dots (`\\.`).
- Use `matches()` to verify whether the entire input matches the pattern.

---

## 🚀 Optimal Approach

Your solution is already the **optimal approach**.

Instead of checking each number manually, the regex itself validates:

- Range (0–255)
- Exactly four parts
- Proper dot separators

### Regex Used

```regex
(25[0-5]|2[0-4]\d|1\d\d|[01]?\d\d?)
```

This represents **one** valid IP segment.

The complete regex is:

```regex
(25[0-5]|2[0-4]\d|1\d\d|[01]?\d\d?)\.
(25[0-5]|2[0-4]\d|1\d\d|[01]?\d\d?)\.
(25[0-5]|2[0-4]\d|1\d\d|[01]?\d\d?)\.
(25[0-5]|2[0-4]\d|1\d\d|[01]?\d\d?)
```

(In Java, the dots are written as `\\.`.)

---

## 🧩 Regex Breakdown

### `25[0-5]`

Matches:

```
250–255
```

Examples:

```
250
251
252
253
254
255
```

---

### `2[0-4]\d`

Matches:

```
200–249
```

Examples:

```
200
215
248
249
```

---

### `1\d\d`

Matches:

```
100–199
```

Examples:

```
100
145
198
199
```

---

### `[01]?\d\d?`

Matches:

```
0–99
```

It covers:

```
0
5
09
45
99
```

The `?` means **optional**.

---

## ⏱️ Time Complexity

### My Solution

```
O(n)
```

where `n` is the length of the input string.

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
O(1)
```

---

## 💻 My Solution

```java
import java.util.Scanner;

public class JavaRegex {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        while (in.hasNext()) {
            String IP = in.next();
            System.out.println(IP.matches(new MyRegex().pattern));
        }

        in.close();
    }
}

class MyRegex {

    String num = "(25[0-5]|2[0-4]\\d|1\\d\\d|[01]?\\d\\d?)";

    public String pattern =
            num + "\\." + num + "\\." + num + "\\." + num;
}
```

---

## 📥 Sample Input

```
000.12.12.034
121.234.12.12
23.45.12.56
00.12.123.123123.123
122.23
Hello.IP
```

---

## 📤 Sample Output

```
true
true
true
false
false
false
```

---

## 📝 Key Learnings

- `matches()` checks whether the **entire string** matches the regex.
- `\\.` matches a literal dot because `.` is a special regex character.
- `|` acts as the OR operator.
- `[]` defines a character class.
- `?` makes the preceding element optional.
- `\d` matches any digit (`0–9`).
- Complex validation rules can often be expressed entirely using regular expressions.
- Breaking a large regex into smaller reusable parts (`num`) improves readability and maintainability.

---

## 📚 Java Concepts Used

- Regular Expressions (Regex)
- `String.matches()`
- Character Classes (`[]`)
- Quantifiers (`?`)
- Alternation (`|`)
- Escape Sequences (`\\.`)
- Scanner Input