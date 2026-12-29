import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int[] size = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int n = size[0];
            int m = size[1];

            int[] uranium = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int row = uranium[0];
            int col = uranium[1];

            boolean aliceWins = n <= 2 || m <= 2 || row == 1 || col == 1 || row == n || col == m;

            long gridSize = ((long) n) * m;
            long safeSquares = gridSize - 5;

            if (aliceWins || safeSquares % 2 == 1) {
                System.out.println("Alice");
            } else {
                System.out.println("Bob");
            }
        }
    }
}
