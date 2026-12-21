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
            int[] x = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int[] y = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            long[][] dp = new long[n][2]; // dp[i][0] = optimal d if sunny is on the left at shop i, dp[i][1] = optimal d if aubrey is on the left at shop i
            boolean [][] computed = new boolean[n][2];

            long lastDecision = x[n - 1] > y[n - 1] ? x[n - 1] - y[n - 1] : 0;
            dp[n - 1][0] = lastDecision;
            dp[n - 1][1] = -lastDecision;
            Arrays.fill(computed[n - 1], true);

            long d = optimize(0, 0, n, x, y, dp, computed);  // turn = true => sunny on left;

            if (d > 0) {
                System.out.println("Sunny");
            } else if (d < 0) {
                System.out.println("Aubrey");
            } else {
                System.out.println("Draw");
            }
        }
    }

    private static long optimize (int i, int turn, int n, int[] x, int[] y, long[][] dp, boolean[][] computed) {
        if (computed[i][turn]) {
            return dp[i][turn];
        }

        long buy = optimize(i + 1, turn , n, x, y, dp, computed);

        int nextTurn = turn == 0 ? 1 : 0;
        long skip = optimize(i + 1, nextTurn, n, x, y, dp, computed);

        long best;

        int d = x[i] - y[i];
        if (turn == 0) {
            best = Math.max(buy + d, skip);
        } else {
            best = Math.min(buy - d, skip);
        }

        computed[i][turn] = true;
        dp[i][turn] = best;

        return best;


    }
}
