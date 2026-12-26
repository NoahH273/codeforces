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
            int n = vals[0];
            int q = vals[1];

            int[] a = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int[] abs = new int[n - 1];
            for (int i = 0; i < n - 1; i++) {
                abs[i] = Math.abs(a[i] - a[i + 1]);
            }

            for (int i = 0; i < q; i++) {
                int[] op = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
                int opcode = op[0];
                if (opcode == 0) {
                    int p = op[1];
                    int v = op[2];
                    a[p] = v;
                    abs[p] = Math.abs(p - a[i + 1]);
                    if (p > 0) {
                        abs[p - 1] = Math.abs(a[p - 1] - v);
                    }

                } else {

                }

            }

        }
    }
}
