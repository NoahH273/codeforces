import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int[] sizes = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int n = sizes[0];
            int m = sizes[1];

            int[] a = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).boxed()
                    .sorted(Comparator.reverseOrder()).mapToInt(Integer::intValue).toArray();
            int[] b = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).boxed()
                    .sorted(Comparator.reverseOrder()).mapToInt(Integer::intValue).toArray();

            long score = (long) (2 * a[0]) + (2 * b[0]);
            int i = 1;
            while (i < n && i < m) {
                int aVal = a[i];
                int bVal = b[i];
                if (aVal + bVal > 0) {
                    score += 2 * aVal;
                    score += 2 * bVal;
                } else {
                    break;
                }
                i++;
            }

            int takeA = i < n ? a[i] : Integer.MIN_VALUE;
            int takeB = i < m ? b[i] : Integer.MIN_VALUE;
            int takePrev = -1 * Math.min(a[i - 1], b[i - 1]);

            score += Math.max(Math.max(takeA, takeB), takePrev);

            System.out.println(score);

        }
    }
}
