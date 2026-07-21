package hackerrank.strings.javaregex;
import java.util.Scanner;

public class JavaRegex {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        while (in.hasNext()) {
            String IP = in.next();
            System.out.println(IP.matches(new MyRegex().pattern));
        }

        in.close();
    }
}

class MyRegex {

    String num = "(25[0-5]|2[0-4]\\d|1\\d\\d|[01]?\\d\\d?)";

    public String pattern = num + "\\." + num + "\\." + num + "\\." + num;
}