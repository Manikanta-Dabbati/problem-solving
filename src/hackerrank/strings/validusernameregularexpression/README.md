# Valid Username Regular Expression

## 📝 Problem

A valid username must satisfy the following rules:

- The first character must be an English alphabet (`A-Z` or `a-z`).
- The remaining characters may contain:
    - English letters
    - Digits (`0-9`)
    - Underscores (`_`)
- The total length must be between **8 and 30 characters** (inclusive).

For each username, print:

- `Valid` if it satisfies all the above rules.
- `Invalid` otherwise.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/valid-username-checker

---

## 💡 Approach (My Solution)

- Define a regular expression that represents all valid usernames.
- Use `String.matches()` to compare each username against the regex.
- Print `Valid` if the username matches; otherwise print `Invalid`.

### Regular Expression Breakdown

```regex
[A-Za-z][A-Za-z0-9_]{7,29}
```

| Part | Meaning |
|------|---------|
| `[A-Za-z]` | First character must be an English letter |
| `[A-Za-z0-9_]` | Remaining characters can be letters, digits, or `_` |
| `{7,29}` | Allow 7 to 29 more characters, making the total length 8–30 |

---

## 🚀 Optimal Approach

Your solution is already the **optimal approach**.

Using a regular expression is the simplest and most efficient way to validate the username according to the given rules.

### Optimal Code Snippet

```java
String regex = "[A-Za-z][A-Za-z0-9_]{7,29}";

if (userName.matches(regex)) {
    System.out.println("Valid");
} else {
    System.out.println("Invalid");
}
```

---

## ⏱️ Time Complexity

### My Solution

```
O(n)
```

where `n` is the length of the username.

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

class UsernameValidator {
    public static final String regularExpression = "[A-Za-z][A-Za-z0-9_]{7,29}";
}

public class ValidUsernameRegularExpression {

    private static final Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        int n = Integer.parseInt(scan.nextLine());

        while (n-- != 0) {

            String userName = scan.nextLine();

            if (userName.matches(UsernameValidator.regularExpression)) {
                System.out.println("Valid");
            } else {
                System.out.println("Invalid");
            }
        }

        scan.close();
    }
}
```

---

## 📥 Sample Input

```
8
Julia
Samantha
Samantha_21
1Samantha
Samantha?10_2A
JuliaZ007
Julia@007
_Julia007
```

---

## 📤 Sample Output

```
Invalid
Valid
Valid
Invalid
Invalid
Valid
Invalid
Invalid
```

---

## 📝 Key Learnings

- Regular expressions provide a concise way to validate string patterns.
- `String.matches()` checks whether the entire string matches a regex.
- Character classes (`[]`) specify a set of allowed characters.
- Quantifiers (`{min,max}`) define how many times a pattern may repeat.
- The first character can have different validation rules from the remaining characters.
- Regex is ideal for input validation tasks such as usernames, emails, passwords, and phone numbers.

---

## 📚 Java Concepts Used

- Regular Expressions (Regex)
- `String.matches()`
- Character Classes (`[]`)
- Quantifiers (`{min,max}`)
- Constants (`static final`)
- Scanner Input