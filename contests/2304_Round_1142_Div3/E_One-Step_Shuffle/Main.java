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
            int[] a = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            if (n == 2) {
                long cost = Math.abs(a[0] - a[1]);
                System.out.println(cost);
                continue;
            }

            long[][] dp = new long[2][2];
            Arrays.fill(dp[0], Math.abs(a[0] - a[1]));
            dp[1][0] = Math.min(Math.abs(a[0] - a[2]), Math.abs(a[1] - a[2])) + Math.abs(a[0] - a[1]);
            dp[1][1] = Math.abs(a[0] - a[2]) + Math.abs(a[2] - a[1]);

            for (int i = 3; i < n; i++) {
                int prev = i % 2;
                int prev2 = (i + 1) % 2;
                long noSwaps = dp[prev][0] + Math.abs(a[i - 1] - a[i]);
                long swapPrev = dp[prev][1] + Math.abs(a[i - 2] - a[i]);
                long noSwapMin = Math.min(noSwaps, swapPrev);

                long swapI = dp[prev2][0] + Math.abs(a[i - 2] - a[i]);
                long swapBoth = dp[prev2][1] + Math.abs(a[i - 3] - a[i]);
                long swapMin = Math.min(swapI, swapBoth) + Math.abs(a[i] - a[i - 1]);

                dp[prev2][0] = noSwapMin;
                dp[prev2][1] = swapMin;
            }

            long min = Math.min(dp[n % 2][0], dp[n % 2][1]);
            System.out.println(min);
        }
    }
}
