import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            String s = in.readLine();
            if (s.charAt(s.length() - 1) == 'L') {
                System.out.println(-1);
                continue;
            }
            
            long len = 1;
            for (int i = s.length() - 1; i >= 0; i--) {
                char c = s.charAt(i);
                if (c == 'S') {
                    len += len + 1;
                } else {
                    len += 1;
                }
            }

            System.out.println(len);

        }
    }
}
