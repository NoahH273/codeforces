import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int[] vals = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int n = vals[0];
            int k = vals[1];
            List<Integer> a = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).boxed().toList();

            long minCost = getCost(19, a, k);
            
            System.out.println(minCost);
        }
    }

    private static long getCost (int bit, List<Integer> a, int k) {
        if (bit < 0) return 0;

        List<Integer> unset = new ArrayList<>();
        List<Integer> set = new ArrayList<>();

        for (int x : a) {
            if ((x >> bit) % 2 == 0) {
                unset.add(x);
            } else {
                set.add(x);
            }
        }

        long penalty = Long.MAX_VALUE;

        if (unset.size() >= k) {
            penalty = Math.min(penalty, getCost(bit - 1, unset, k));
        }
        if (set.size() >= k) {
            penalty = Math.min(penalty, getCost(bit - 1, set, k));
        }
        if (unset.size() < k && set.size() < k) {
            long cost = (long) Math.pow(2, bit);
            penalty = Math.min(penalty, cost + getCost(bit - 1, a, k));
        }

        return penalty;
    }
}
