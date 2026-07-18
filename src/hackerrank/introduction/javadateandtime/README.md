# Java Date and Time

## 📝 Problem

Given a date in the format:

```
MM DD YYYY
```

Determine and print the corresponding day of the week in uppercase.

> **Note:** This solution uses the `java.time` package (`LocalDate`), which is available only in **Java 8 and later**.

---

## 🔗 Problem Link

https://www.hackerrank.com/challenges/java-date-and-time

---

## ☕ Java Version

**Java 8 or later** is required because this solution uses:

- `java.time.LocalDate`
- `DayOfWeek`

---

## 💡 Approach

- Read the month, day, and year.
- Create a `LocalDate` object using:
  ```java
  LocalDate.of(year, month, day)
  ```
- Retrieve the day of the week using:
  ```java
  getDayOfWeek()
  ```
- Convert the result to uppercase using `toString()`.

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
import java.io.*;
import java.time.*;

class Result {

    public static String findDay(int month, int day, int year) {
        return LocalDate.of(year, month, day).getDayOfWeek().toString();
    }
}

public class JavaDateAndTime {

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] firstMultipleInput = bufferedReader.readLine().trim().split(" ");

        int month = Integer.parseInt(firstMultipleInput[0]);
        int day = Integer.parseInt(firstMultipleInput[1]);
        int year = Integer.parseInt(firstMultipleInput[2]);

        String res = Result.findDay(month, day, year);

        bufferedWriter.write(res);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
```

---

## 📥 Sample Input

```
08 05 2015
```

---

## 📤 Sample Output

```
WEDNESDAY
```