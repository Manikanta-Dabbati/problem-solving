package hackerrank.introduction.javaendoffile;

import java.io.*;
import java.util.*;

public class JavaEndOfFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int i = 1;

        while (scanner.hasNext()) {
            String input = scanner.nextLine();
            System.out.println(i++ + " " + input);
        }

        scanner.close();
    }
}