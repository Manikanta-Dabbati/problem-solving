# Pattern Syntax Checker

## 📝 Problem

Given several regular expression patterns, determine whether each pattern is **syntactically valid**.

- Print **`Valid`** if the pattern can be compiled successfully.
- Otherwise, print **`Invalid`**.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/pattern-syntax-checker

---

## 💡 Approach (My Solution)

- Read the number of test cases.
- For each regular expression:
    - Attempt to compile it using `Pattern.compile()`.
    - If compilation succeeds, print `Valid`.
    - If a `PatternSyntaxException` is thrown, print `Invalid`.

This works because `Pattern.compile()` validates the syntax of the regular expression before creating the pattern.

---

## 🚀 Optimal Approach

Your solution is already the **optimal approach**.

Java's regex engine automatically checks whether a pattern is valid during compilation.

### Optimal Code Snippet

```java
try {
    Pattern.compile(pattern);
    System.out.println("Valid");
} catch (PatternSyntaxException e) {
    System.out.println("Invalid");
}
```

No additional optimization is possible since Java itself performs the syntax validation.

---

## ⏱️ Time Complexity

### My Solution

```
O(n)
```

where `n` is the length of the regular expression.

Each pattern is scanned once during compilation.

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

(ignoring the internal memory used by Java's regex engine)

### Optimal Solution

```
O(1)
```

---

## 💻 My Solution

```java
import java.util.Scanner;
import java.util.regex.*;

public class PatternSyntaxChecker {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int testCases = Integer.parseInt(in.nextLine());

        while (testCases > 0) {

            String pattern = in.nextLine();

            try {
                Pattern.compile(pattern);
                System.out.println("Valid");
            } catch (PatternSyntaxException e) {
                System.out.println("Invalid");
            }

            testCases--;
        }

        in.close();
    }
}
```

---

## 📥 Sample Input

```
3
([A-Z])(.+)
[AZ[a-z](a-z)
batcatpat(nat
```

---

## 📤 Sample Output

```
Valid
Invalid
Invalid
```

---

## 📝 Key Learnings

- `Pattern.compile()` compiles a regular expression into a `Pattern` object.
- If the regex syntax is invalid, Java throws a `PatternSyntaxException`.
- `try-catch` is an effective way to handle invalid regular expressions.
- Regular expressions are validated during compilation, not while matching.
- `Pattern` belongs to the `java.util.regex` package.
- Exception handling allows programs to continue executing even when some patterns are invalid.

---

## 📚 Java Concepts Used

- Regular Expressions (Regex)
- `Pattern` Class
- `Pattern.compile()`
- `PatternSyntaxException`
- Exception Handling (`try-catch`)
- Scanner Input