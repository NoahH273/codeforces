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
            int s = vals[1];

            if (n == 1) {
                System.out.println(s);
                continue;
            }

            int sum = (int) ((Math.pow(n, 2) + n) / 2);
            if (sum > s) {
                System.out.println(-1);
                continue;
            }

            int min = 1;
            int max = n;
            int shifts = (s - sum) / n;
            sum += n * shifts;
            min += shifts;
            max += shifts;

            int dif = s - sum;

            for (int i = min; i <= max - dif; i++) {
                System.out.print(i + " ");
            }

            for (int i = max - dif + 2; i <= max + 1; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
