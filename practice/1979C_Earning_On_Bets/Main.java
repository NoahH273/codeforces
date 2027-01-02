import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int n = Integer.parseInt(in.readLine());
            int[] k = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            int target = 1;
            for (int x : k) {
                target = lcm(target, x);
            }

            int[] x = new int[n];
            long c = 0;
            for (int i = 0; i < n; i++) {
                int bet = target / k[i];
                x[i] = bet;
                c += bet;
            }

            for (int i = 0; i < n; i++) {
                int bet = x[i];
                if (bet * k[i] <= c) {
                    c = -1;
                    break;
                }
            }

            if (c == -1) {
                System.out.println(-1);
            } else {
                StringBuilder s = new StringBuilder();
                for (int i = 0; i < n; i++) {
                    s.append(x[i] + " ");
                }
                System.out.println(s.toString());
            }

        }
    }

    private static int lcm(int a, int b) {
        int a2 = a;
        int b2 = b;
        while (b2 != 0) {
            int temp = a2;
            a2 = b2;
            b2 = temp % b2;
        }

        return (a / a2) * b;
    }
}
