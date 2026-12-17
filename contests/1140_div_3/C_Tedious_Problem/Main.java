import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int[] vals = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int len = vals[0];
            int x = vals[1];
            int[] arr = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            long prev = 0;
            StringBuilder res = new StringBuilder();

            for (int i = 0; i < len; i++) {
                long cur = arr[i];
                long best = Long.MAX_VALUE;
                char c = '?';

                if (cur >= prev) {
                    best = cur;
                    c = '-';
                } 
                
                if (cur + x >= prev && cur + x < best) {
                    best = cur + x;
                    c = '+';
                }
                
                if (cur * x >= prev && cur * x < best) {
                    best = cur * x;
                    c = '*';
                } 

                if (best == Long.MAX_VALUE) {
                    break;
                }

                prev = best;

                res.append(c);
            }

            if (res.length() != len) {
                System.out.println(-1);
            } else {
                System.out.println(res.toString());
            }
        }
    }
}