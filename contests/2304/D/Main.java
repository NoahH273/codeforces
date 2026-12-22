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
            String s = in.readLine();
            int n = vals[0];
            int k = vals[1];

            int oCount = 0;
            int lastW = -1;
            int oBeforeW = 0;
            int prevW = -1;
            int oBeforePrevW = 0;
            int lastL = -1;
            int oBeforeL = 0;
            int maxLen = 0;
            for (int i = 0; i < n; i++) {
                char c = s.charAt(i);
                switch (c) {
                    case 'o' -> oCount++;
                    case 'w' -> {
                        prevW = lastW;
                        oBeforePrevW = oBeforeW;
                        lastW = i;
                        oBeforeW = oCount;
                    }
                    case 'l' -> {
                        if (lastW > lastL) {
                            int spotsLeft = lastW - oBeforeW;
                            int extraOs = Math.min(spotsLeft, k);
                            if (oBeforeW + extraOs > 0) {
                                int len = oBeforeW + extraOs + 2;
                                maxLen = Math.max(maxLen, len);
                            }
                        }   
                        lastL = i;
                        oBeforeL = oCount;
                    }
                    default -> {
                    }
                }
            }

            
            // try setting W to lastL - 1
            if (lastL > 1 && k > 0) {
                if (s.charAt(lastL - 1) == 'o') oBeforeL--;
                int spotsLeft = lastL - oBeforeL - 1;
                int extraOs = Math.min(spotsLeft, k - 1);
                if (oBeforeL + extraOs > 0) {
                    int len = oBeforeL + extraOs + 2;
                    maxLen = Math.max(maxLen, len);
                }
            }


            // try setting n - 1 to L, keep W
            if (k > 0) {
                if (s.charAt(n - 1) == 'w') {
                    lastW = prevW;
                    oBeforeW = oBeforePrevW;
                }
                if (lastW > 0) {
                    int spotsLeft = lastW - oBeforeW;
                    int extra0s = Math.min(spotsLeft, k - 1);
                    if (oBeforeW + extra0s > 0) {
                        int len = oBeforeW + extra0s + 2;
                        maxLen = Math.max(maxLen, len);
                    }
                }
            }

            // try setting n - 2 to W and n - 1 to L
            if (k >= 2) {
                if (s.charAt(n - 1) == 'o') oCount--;
                if (s.charAt(n - 2) == 'o') oCount--;
                int spotsLeft = n - 2 - oCount;
                int extraOs = Math.min(spotsLeft, k - 2);
                if (oCount + extraOs > 0) {
                    int len = oCount + extraOs + 2;
                    maxLen = Math.max(maxLen, len);
                }

            }

            System.out.println(maxLen);
        }
    }
}
