import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        //int t = Integer.parseInt(in.readLine());
        //for (int _t = 0; _t < t; _t++) {
        int n = Integer.parseInt(in.readLine());
        int[] costs = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        long swap = costs[0];
        long noSwap = 0;

        String prevS = in.readLine();
        String revPrevS = new StringBuilder(prevS).reverse().toString();

        for (int i = 1; i < n; i++) {
            String s = in.readLine();
            String revS = new StringBuilder(s).reverse().toString();

            long prevSwap = 0, curSwap = 0, bothSwap = 0, neitherSwap = 0;
            if (swap == Long.MAX_VALUE) {
                prevSwap = Long.MAX_VALUE;
                bothSwap = Long.MAX_VALUE;
            } else {
                prevSwap = revPrevS.compareTo(s) <= 0 ? swap : Long.MAX_VALUE;
                bothSwap = revPrevS.compareTo(revS) <= 0 ? swap + costs[i] : Long.MAX_VALUE;
            }

            if (noSwap == Long.MAX_VALUE) {
                curSwap = Long.MAX_VALUE;
                neitherSwap = Long.MAX_VALUE;
            } else {
                curSwap = prevS.compareTo(revS) <= 0 ? noSwap + costs[i] : Long.MAX_VALUE;
                neitherSwap = prevS.compareTo(s) <= 0 ? noSwap : Long.MAX_VALUE;
            }

            swap = Math.min(curSwap, bothSwap);
            noSwap = Math.min(prevSwap, neitherSwap);

            if (swap == Long.MAX_VALUE && noSwap == Long.MAX_VALUE) {
                break;
            }

            prevS = s;
            revPrevS = revS;
        }

        long min = Math.min(swap, noSwap);
        if (min == Long.MAX_VALUE) min = -1;

        System.out.println(min);
        //}
    }
}
