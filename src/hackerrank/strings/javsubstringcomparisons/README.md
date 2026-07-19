# Java Substring Comparisons

## 📝 Problem

Given a string `s` and an integer `k`, find and print the **lexicographically smallest** and **largest** substrings of length `k`.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-string-compare

---

## 💡 Approach (My Solution)

- Initialize both the smallest and largest substrings with the first substring of length `k`.
- Generate every possible substring of length `k`.
- Compare each substring with the current smallest character by character.
- Update the smallest substring whenever a smaller substring is found.
- Similarly, compare each substring with the current largest and update it whenever a larger substring is found.
- Return the smallest and largest substrings.

---

## 🚀 Optimal Approach

Java's `compareTo()` method performs lexicographical comparison directly, making the solution much shorter and easier to understand.

### Optimal Code Snippet

```java
String smallest = s.substring(0, k);
String largest = s.substring(0, k);

for (int i = 1; i <= s.length() - k; i++) {
    String current = s.substring(i, i + k);

    if (current.compareTo(smallest) < 0) {
        smallest = current;
    }

    if (current.compareTo(largest) > 0) {
        largest = current;
    }
}

System.out.println(smallest);
System.out.println(largest);
```

---

## ⏱️ Time Complexity

### My Solution

```
O((n - k + 1) × k)
```

where:

- `n` = length of the string
- `k` = substring length

Each substring comparison may examine up to `k` characters.

### Optimal Solution

```
O((n - k + 1) × k)
```

Although `compareTo()` simplifies the code, it still compares characters until a difference is found.

---

## 💾 Space Complexity

### My Solution

```
O(k)
```

Only one substring of length `k` is stored at a time.

### Optimal Solution

```
O(k)
```

---

## 💻 My Solution

```java
import java.util.Scanner;

public class JavaSubstringComparisons {

    public static String getSmallestAndLargest(String s, int k) {
        String smallest = s.substring(0, k);
        String largest = s.substring(0, k);

        for (int i = 1; i <= s.length() - k; i++) {
            String current = s.substring(i, i + k);

            for (int j = 0; j < k; j++) {
                if (current.charAt(j) < smallest.charAt(j)) {
                    smallest = current;
                    break;
                } else if (current.charAt(j) > smallest.charAt(j)) {
                    break;
                }
            }

            for (int j = 0; j < k; j++) {
                if (current.charAt(j) > largest.charAt(j)) {
                    largest = current;
                    break;
                } else if (current.charAt(j) < largest.charAt(j)) {
                    break;
                }
            }
        }

        return smallest + "\n" + largest;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String s = scan.next();
        int k = scan.nextInt();

        scan.close();

        System.out.println(getSmallestAndLargest(s, k));
    }
}
```

---

## 📥 Sample Input

```
welcometojava
3
```

---

## 📤 Sample Output

```
ava
wel
```

---

## 📝 Key Learnings

- Lexicographical comparison compares strings character by character.
- Every substring of length `k` can be generated using `substring(i, i + k)`.
- Manual character-by-character comparison helps understand how lexicographical ordering works internally.
- `compareTo()` provides a simpler and more readable way to perform lexicographical comparisons.
- Breaking the comparison loop as soon as characters differ improves efficiency.