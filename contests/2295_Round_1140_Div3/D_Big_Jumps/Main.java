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
            long total = 0;
            long marked = 0;
            char prev = '?';

            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                if (c == prev) {
                    marked++;
                } else if (c == 'R' && prev == 'L' || c == 'L' && prev == 'R' || c == 'U' && prev == 'D' || c == 'D' && prev == 'U') {
                    total += marked;
                    marked++;
                } else {
                    marked = 1;
                }
                prev = c;
            }
            System.out.println(total);
        }
    }
}