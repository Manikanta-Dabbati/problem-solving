# Java String Reverse

## 📝 Problem

Given a string `A`, determine whether it is a palindrome.

A palindrome is a string that reads the same forward and backward.

- Print `Yes` if the string is a palindrome.
- Otherwise, print `No`.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-string-reverse

---

## 💡 Approach (My Solution)

- Read the input string.
- Initialize two pointers:
    - `left` at the beginning of the string.
    - `right` at the end of the string.
- Compare the characters at both pointers.
- If any pair of characters is different, print `No` and terminate the program.
- Otherwise, move both pointers toward the center.
- If all characters match, print `Yes`.

---

## 🚀 Optimal Approach

A concise approach is to reverse the string using `StringBuilder` and compare it with the original string.

### Optimal Code Snippet

```java
String reversed = new StringBuilder(A).reverse().toString();

if (A.equals(reversed)) {
    System.out.println("Yes");
} else {
    System.out.println("No");
}
```

Alternatively, the two-pointer approach (your solution) is often preferred because it avoids creating an extra string.

---

## ⏱️ Time Complexity

### My Solution

```
O(n)
```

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

### Optimal Solution (`StringBuilder`)

```
O(n)
```

> The `StringBuilder` approach creates an additional reversed string, whereas the two-pointer approach compares characters in place.

---

## 💻 My Solution

```java
import java.util.*;

public class JavaStringReverse {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String A = sc.next();

        int left = 0;
        int right = A.length() - 1;

        while (left < right) {
            if (A.charAt(left) != A.charAt(right)) {
                System.out.print("No");
                sc.close();
                return;
            }
            left++;
            right--;
        }

        System.out.print("Yes");

        sc.close();
    }
}
```

---

## 📥 Sample Input

```
madam
```

---

## 📤 Sample Output

```
Yes
```

### Another Example

#### 📥 Sample Input

```
hello
```

#### 📤 Sample Output

```
No
```

---

## 📝 Key Learnings

- A palindrome reads the same from both ends.
- The two-pointer technique is an efficient way to compare characters from both ends of a string.
- The two-pointer approach is more space-efficient than reversing the string.
- `StringBuilder.reverse()` is a convenient built-in method but requires additional memory.
- Early termination (`return`) avoids unnecessary comparisons once a mismatch is found.