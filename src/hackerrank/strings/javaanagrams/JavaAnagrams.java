package hackerrank.strings.javaanagrams;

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