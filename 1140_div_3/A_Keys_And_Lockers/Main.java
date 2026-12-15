import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int numKeys = Integer.parseInt(in.readLine());
            int[] keys = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            int minKey = Integer.MAX_VALUE;
            for (int i = 0; i < numKeys; i++) {
                int key = keys[i]; 
                if (key % 3 == 1 || key % 3 == 0) {
                    minKey = Math.min(minKey, key);
                }
            }
            int res = minKey == Integer.MAX_VALUE ? -1 : minKey;
            System.out.println(res);

        }
    }
}