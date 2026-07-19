package hackerrank.strings.javastringreverse;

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
