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

            int max = 0;
            int maxPos = -1;

            for (int i = 0; i < n; i++) {
                if (a[i] > max) {
                    max = a[i];
                    maxPos = i;
                }
            }

            if (a[n - 1] == max) {
                maxPos = n - 1;
            }

            int penalty = 2;
            if (maxPos == 0 || maxPos == n - 1) {
                penalty = 1;
            }

            System.out.println(max - penalty);

        }
    }
}
