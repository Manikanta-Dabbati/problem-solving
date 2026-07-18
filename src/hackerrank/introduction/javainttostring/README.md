# Java Int to String

## 📝 Problem

You are given an integer `n`. Convert it into a `String` without using any prohibited methods and verify that the conversion is successful.

If the conversion is correct, print:

```
Good job
```

Otherwise, print:

```
Wrong answer.
```

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-int-to-string

---

## 💡 Approach

- Read the integer using a `Scanner`.
- Convert the integer to a `String`.
- Convert the string back to an integer using `Integer.parseInt()`.
- Compare it with the original integer.
- If both values are equal, print `Good job`; otherwise, print `Wrong answer.`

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
import java.util.*;
import java.security.*;

public class JavaIntToString {

    public static void main(String[] args) {

        DoNotTerminate.forbidExit();

        try {
            Scanner in = new Scanner(System.in);
            int n = in.nextInt();
            in.close();

            String s = n + "";

            if (n == Integer.parseInt(s)) {
                System.out.println("Good job");
            } else {
                System.out.println("Wrong answer.");
            }
        } catch (DoNotTerminate.ExitTrappedException e) {
            System.out.println("Unsuccessful Termination!!");
        }
    }
}

// The following class will prevent you from terminating the code using exit(0)!
class DoNotTerminate {

    public static class ExitTrappedException extends SecurityException {

        private static final long serialVersionUID = 1;
    }

    public static void forbidExit() {
        final SecurityManager securityManager = new SecurityManager() {
            @Override
            public void checkPermission(Permission permission) {
                if (permission.getName().contains("exitVM")) {
                    throw new ExitTrappedException();
                }
            }
        };
        System.setSecurityManager(securityManager);
    }
}
```

---

## 📥 Sample Input

```
100
```

---

## 📤 Sample Output

```
Good job
```