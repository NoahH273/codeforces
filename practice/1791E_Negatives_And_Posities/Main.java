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
            boolean evenNegatives = true;
            long sum = 0;
            int minMagnitude = Math.abs(a[0]);

            for (int x : a) {
                if (x < 0) {
                    evenNegatives = !evenNegatives;
                }
                int abs = Math.abs(x);
                sum += abs;
                minMagnitude = Math.min(minMagnitude, abs);
            }

            if (evenNegatives) {
                System.out.println(sum);
            } else {
                System.out.println(sum - (2 * minMagnitude));
            }
        }
    }
}
