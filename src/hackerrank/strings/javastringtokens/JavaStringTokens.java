package hackerrank.strings.javastringtokens;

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