# Java Anagrams

## 📝 Problem

Two strings are called **anagrams** if they contain the same characters with the same frequencies, regardless of their order.

Given two strings, determine whether they are anagrams.

- Print **`Anagrams`** if they are anagrams.
- Otherwise, print **`Not Anagrams`**.

The comparison should be **case-insensitive**.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-anagrams

---

## 💡 Approach (My Solution)

- If the lengths of the two strings are different, they cannot be anagrams.
- Convert both strings to uppercase to perform a case-insensitive comparison.
- Create two frequency arrays of size **26** (one for each alphabet).
- Count the occurrences of each character in both strings.
- Compare the two frequency arrays.
- If every frequency matches, the strings are anagrams.

---

## 🚀 Optimal Approach

Instead of maintaining two frequency arrays, we can use **a single frequency array**.

- Increment the count for each character in the first string.
- Decrement the count for each character in the second string.
- Finally, check whether every frequency is zero.

This reduces memory usage while keeping the same time complexity.

### Optimal Code Snippet

```java
a = a.toUpperCase();
b = b.toUpperCase();

int[] freq = new int[26];

for (int i = 0; i < a.length(); i++) {
    freq[a.charAt(i) - 'A']++;
    freq[b.charAt(i) - 'A']--;
}

for (int count : freq) {
    if (count != 0) {
        return false;
    }
}

return true;
```

Another common approach is:

```java
char[] first = a.toUpperCase().toCharArray();
char[] second = b.toUpperCase().toCharArray();

Arrays.sort(first);
Arrays.sort(second);

return Arrays.equals(first, second);
```

However, sorting takes **O(n log n)** time, making the frequency-array approach more efficient.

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

The frequency arrays have a fixed size of 26.

### Optimal Solution

```
O(1)
```

---

## 💻 My Solution

```java
import java.util.Scanner;

public class JavaAnagrams {

    static boolean isAnagram(String a, String b) {

        if (a.length() != b.length()) {
            return false;
        }

        int[] freq1 = new int[26];
        a = a.toUpperCase();

        for (int i = 0; i < a.length(); i++) {
            freq1[a.charAt(i) - 'A']++;
        }

        int[] freq2 = new int[26];
        b = b.toUpperCase();

        for (int i = 0; i < b.length(); i++) {
            freq2[b.charAt(i) - 'A']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String a = scan.next();
        String b = scan.next();

        scan.close();

        boolean ret = isAnagram(a, b);

        System.out.println(ret ? "Anagrams" : "Not Anagrams");
    }
}
```

---

## 📥 Sample Input

```
anagram
margana
```

---

## 📤 Sample Output

```
Anagrams
```

### Another Example

#### 📥 Sample Input

```
Hello
helloo
```

#### 📤 Sample Output

```
Not Anagrams
```

---

## 📝 Key Learnings

- Anagrams must have the **same characters** with the **same frequencies**.
- Always compare the string lengths before processing.
- Converting both strings to the same case enables case-insensitive comparison.
- Frequency arrays are an efficient way to count character occurrences.
- For English alphabets, a frequency array of size **26** provides **O(n)** time and **O(1)** auxiliary space.
- Using a single frequency array is more memory-efficient than maintaining two separate arrays.
- Sorting can also solve the problem but is slower (`O(n log n)`) than the frequency-array approach.