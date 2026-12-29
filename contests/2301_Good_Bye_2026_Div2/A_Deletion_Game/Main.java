import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int n = Integer.parseInt(in.readLine());
            int[] a = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

            Set<Integer> deletable = new HashSet<Integer>();

            for (int i = 0; i < n; i++) {
                for (int x = i; x < n; x++) {
                    deletable.add(a[i] + a[x]);
                }
            }

            int deleteCount = 0;
            for (int i = 0; i < n; i++) {
                if (deletable.contains(a[i])) {
                    deleteCount++;
                }
                
            }

            System.out.println(deleteCount);

        }
    }
}
