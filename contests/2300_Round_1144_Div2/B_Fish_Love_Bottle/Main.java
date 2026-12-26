import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            long[] vals = Arrays.stream(in.readLine().split(" ")).mapToLong(Long::parseLong).toArray();
            long n = vals[0];
            long m = vals[1];
            long l1 = vals[2];
            long r1 = vals[3];
            long l2 = vals[4];
            long r2 = vals[5];

            long d = l2 - l1;

            if (n <= l1) {
                System.out.println("Cat");
                continue;
            }
            
            if (m + l1 <= l2) {
                System.out.println("Fish");
                continue;
            }

            if (d < 0) {
                System.out.println("Cat");
            } else if (d > 0) {
                System.out.println("Fish");
            } else {
                if (n > m + l1) {
                    System.out.println("Fish");
                } else {
                    System.out.println("Cat");
                }
            }
        }
    }
}