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
            int l = vals[0];
            int a = vals[1];
            int b = vals[2];

            int[] strawberries = new int[l];
            int i = 0;
            while (strawberries[i] != 1) {
                strawberries[i] = 1;
                i += a;
                i %= l;
            }

            i = 0;
            int[] blueberries = new int[l];
            while (blueberries[i] != 1) {
                blueberries[i] = 1;
                i += b;
                i %= l;
            }
            
            int ideal = 0;
            for (int x = 0; x < l; x++) {
                if (blueberries[x] == 1 && strawberries[x] == 1) ideal++;
            }

            System.out.println(ideal);
        }
    }
}
