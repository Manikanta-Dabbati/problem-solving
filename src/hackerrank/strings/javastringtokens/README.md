# Java String Tokens

## 📝 Problem

Given a string `s`, split it into tokens using the following delimiters:

```
 !,?._'@
```

Print:

1. The number of tokens.
2. Each token on a new line.

If the string contains no valid tokens, print `0`.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-string-tokens

---

## 💡 Approach (My Solution)

- Read the input string.
- Traverse the string character by character.
- Check whether the current character is an alphabet.
- Build the current word until a delimiter is encountered.
- Store each completed word in an array.
- Print the total number of words followed by each word.

---

## 🚀 Optimal Approach

Java provides the `split()` method with regular expressions, making this problem much simpler.

### Optimal Code Snippet

```java
String[] tokens = s.trim().split("[ !,?._'@]+");

if (s.trim().isEmpty()) {
    System.out.println(0);
} else {
    System.out.println(tokens.length);

    for (String token : tokens) {
        System.out.println(token);
    }
}
```

The regular expression:

```text
[ !,?._'@]+
```

matches one or more delimiters, allowing the string to be split efficiently.

---

## ⏱️ Time Complexity

### My Solution

```
O(n)
```

where `n` is the length of the string.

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

for storing the extracted tokens.

### Optimal Solution

```
O(n)
```

---

## 💻 My Solution

```java
import java.io.*;
import java.util.*;

public class JavaStringTokens {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String s = scan.nextLine();
        String uppString = s.toUpperCase();

        String[] words = new String[s.length()];
        String word = "";
        int p = 0;

        for (int i = 0; i < s.length(); i++) {
            if ((int) uppString.charAt(i) >= 65 && (int) uppString.charAt(i) <= 91) {
                word += s.charAt(i);
            } else {
                if (word.equals("")) {
                    continue;
                }

                words[p] = word;
                word = "";
                p++;
            }
        }

        if (!word.isEmpty()) {
            words[p] = word;
            p++;
        }

        System.out.println(p);

        for (int i = 0; i < p; i++) {
            System.out.println(words[i]);
        }

        scan.close();
    }
}
```

---

## 📥 Sample Input

```
He is a very very good boy, isn't he?
```

---

## 📤 Sample Output

```
10
He
is
a
very
very
good
boy
isn
t
he
```

---

## 📝 Key Learnings

- A token is a sequence of characters separated by delimiters.
- Strings can be processed manually by traversing character by character.
- Regular expressions make tokenization much simpler and more readable.
- `split()` combined with a regex is the preferred solution in Java.
- `trim()` removes leading and trailing whitespace, preventing empty tokens.
- Consecutive delimiters should be treated as a single separator.