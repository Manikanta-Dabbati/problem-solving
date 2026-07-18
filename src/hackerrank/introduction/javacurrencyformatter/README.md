# Java Currency Formatter

## 📝 Problem

Given a double-precision number representing a payment amount, format and display the currency according to the following locales:

- US
- India
- China
- France

Each locale should display the payment using its respective currency format.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-currency-formatter

---

## 💡 Approach

- Read the payment amount as a `double`.
- Use `NumberFormat.getCurrencyInstance()` with different `Locale` objects.
- Format the payment according to each locale.
- Print the formatted currency values.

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
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class JavaCurrencyFormatter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double payment = scanner.nextDouble();
        scanner.close();

        String us = NumberFormat.getCurrencyInstance(Locale.US).format(payment);
        String india = NumberFormat.getCurrencyInstance(new Locale("en", "IN")).format(payment);
        String china = NumberFormat.getCurrencyInstance(Locale.CHINA).format(payment);
        String france = NumberFormat.getCurrencyInstance(Locale.FRANCE).format(payment);

        System.out.println("US: " + us);
        System.out.println("India: " + india);
        System.out.println("China: " + china);
        System.out.println("France: " + france);
    }
}
```

---

## 📥 Sample Input

```
12324.134
```

---

## 📤 Sample Output

```
US: $12,324.13
India: Rs.12,324.13
China: ￥12,324.13
France: 12 324,13 €
```