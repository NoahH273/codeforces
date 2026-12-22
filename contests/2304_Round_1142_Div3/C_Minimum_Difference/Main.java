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

            int base = (int) ((Math.pow(n, 2) - n) / 2);

            int x = s - base;

            if (x <= n - 1) {
                System.out.println(-1);
                continue;
            }

            int min = 1;
            int seriesMax = n - 1;
            int max = x;

            while (max - seriesMax > n) {
                min++;
                seriesMax++;
                max -= n - 1;
            }

            int gap = max - seriesMax;
            int moveTerms = (gap - 1) / 2;
            max -= moveTerms;

            for (int i = min; i <= seriesMax - moveTerms; i++) {
                System.out.print(i + " ");
            }

            for (int i = max - moveTerms; i <= max; i++) {
                System.out.print(i + " ");
            }

            System.out.println();
            
        }
    }
}
