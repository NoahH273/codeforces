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
            int k = vals[1];
            int p = vals[2];

            int[] joy = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            Arrays.sort(joy);

            long total = 0;
            int streakLen = 0;
            long streakJoy = 0;
            for (int j : joy) {
                streakLen++;
                streakJoy += j;
                
                if (streakLen == k) {
                    if (streakJoy < p) {
                        total += p;
                    } else {
                        total += streakJoy;
                    }
                    streakLen = 0;
                    streakJoy = 0;
                }
            }
            total += streakJoy;

            System.out.println(total);
        }
    }
}
