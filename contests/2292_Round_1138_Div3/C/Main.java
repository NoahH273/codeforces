import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int n = Integer.parseInt(in.readLine());
            String s = in.readLine();
            if (n % 2 == 1) {
                System.out.println("NO");
                continue;
            }

            char first = ' ';
            char second = ' ';
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (first == ' ') {
                    first = c;
                } else if (second == ' ') {
                    if (c == first) {
                        first = ' ';
                    } else {
                        second = c;
                    }
                } else {
                    if (c == first) {
                        first = second == '0' ? '1' : '0';
                        second = ' ';
                    } else {    // then c must == second
                        second = ' ';
                    }
                }
            }

            if (first == ' ' && second == ' ') {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
