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

            int total = n;
            char prev = s.charAt(0);
            for (int i = 1; i < n; i++) {
                char cur = s.charAt(i);
                if (prev == 'R') {
                    total--;
                    prev = 'B';
                } else {
                    prev = cur;
                }
            }

            if (prev == 'R') {
                total--;
            }

            System.out.println(total);
        }
    }
}
