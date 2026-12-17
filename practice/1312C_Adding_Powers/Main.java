import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int[] nk = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int n = nk[0];
            int k = nk[1];
            long[] a = Arrays.stream(in.readLine().split(" ")).mapToLong(Long::parseLong).toArray();

            long max = Arrays.stream(a).max().getAsLong();
            if (max == 0) {
                System.out.println("YES");
                continue;
            }

            long maxPow = 1;
            int e = 0;
            while (maxPow <= max) {
                maxPow *= k;
                e++;
            }

            maxPow /= k;
            e--;


            boolean[] used = new boolean[e + 1];
            boolean valid = true;

            for (long num : a) {
                long curPow = maxPow;
                int curE = e;

                while (num > 0 && curE >= 0) {
                    if (num >= curPow) {
                        if (used[curE]) {
                            break;
                        }

                        num -= curPow;
                        used[curE] = true;
                    }

                    curE--;
                    curPow /= k;
                }

                if (num != 0) {
                    valid = false;
                }

                if (!valid) break;
            }

            if (valid) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}