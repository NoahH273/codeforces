import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int n = Integer.parseInt(in.readLine());
            int power = Integer.MAX_VALUE - 1;
            int pos = 0;
            int restCount = 0;
            boolean possible = true;
            for (int i = 0; i < n; i++) {
                int[] vals = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
                int x = vals[0];
                int h = vals[1];
                if (x - pos + h <= power + 1) {
                    if (x - pos + h == power + 1) {
                        restCount++;
                    }
                } else {
                    possible = false;
                }
                pos = x;
                power = h;
            }

            if (possible) {
                System.out.println(restCount);
            } else {
                System.out.println(-1);
            }

        }
    }
}
