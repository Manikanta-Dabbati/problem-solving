package hackerrank.strings.javastringsintoduction;

import java.io.*;
import java.util.*;

public class JavaStringsIntroduction {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String A = sc.next();
        String B = sc.next();

        System.out.println(A.length() + B.length());

        int minLength;

        if (B.length() > A.length()) {
            minLength = A.length();
        } else {
            minLength = B.length();
        }

        boolean isPrinted = false;

        for (int i = 0; i < minLength; i++) {
            if (A.charAt(i) > B.charAt(i)) {
                System.out.println("Yes");
                isPrinted = true;
                break;
            } else if (A.charAt(i) < B.charAt(i)) {
                System.out.println("No");
                isPrinted = true;
                break;
            }
        }

        if (!isPrinted) {
            if (A.length() > B.length()) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }

        String newString1 = "" + (char) ((int) A.charAt(0) - 32);
        String newString2 = "" + (char) ((int) B.charAt(0) - 32);

        for (int i = 1; i < A.length(); i++) {
            newString1 += A.charAt(i);
        }

        for (int i = 1; i < B.length(); i++) {
            newString2 += B.charAt(i);
        }

        System.out.print(newString1 + " " + newString2);

        sc.close();
    }
}