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

            boolean pair = false;
            for (int i = 1; i < s.length(); i++) {
                if (s.charAt(i) == s.charAt(i - 1)) {
                    pair = true;
                    break;
                }
            }

            if (pair) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }

        }
    }
}
