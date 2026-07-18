# Java Static Initializer Block

## 📝 Problem

You are given the **breadth (`B`)** and **height (`H`)** of a parallelogram.

- If both values are positive, calculate and print the area.
- If either value is less than or equal to zero, print the following exception message:

```
java.lang.Exception: Breadth and height must be positive
```

The input values must be initialized inside a **static initialization block**.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-static-initializer-block

---

## 💡 Approach

- Declare `B`, `H`, and a boolean flag as static variables.
- Use a static initialization block to:
    - Read the input values.
    - Validate whether both are positive.
    - Set the flag accordingly.
- In the `main()` method:
    - If the flag is `true`, calculate and print the area.
    - Otherwise, the exception message has already been printed by the static block.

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

public class JavaStaticInitializerBlock {

    static int B;
    static int H;
    static boolean flag = true;

    static {
        Scanner scanner = new Scanner(System.in);

        B = scanner.nextInt();
        H = scanner.nextInt();

        if (B <= 0 || H <= 0) {
            flag = false;
            System.out.print("java.lang.Exception: Breadth and height must be positive");
        }

        scanner.close();
    }

    public static void main(String[] args) {
        if (flag) {
            int area = B * H;
            System.out.print(area);
        }
    }
}
```

---

## 📥 Sample Input

```
1
3
```

---

## 📤 Sample Output

```
3
```

### Another Example

#### 📥 Sample Input

```
-1
2
```

#### 📤 Sample Output

```
java.lang.Exception: Breadth and height must be positive
```