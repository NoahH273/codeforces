import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int[] vals = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int n = vals[0];
        int m = vals[1];

        // calculate min pairs
        int q = n / m;
        int r = n % m;
        long smallTeamPairs = (m - r) * getParticipants(q);
        long largeTeamPairs = r * getParticipants(q + 1);
        long minPairs = smallTeamPairs + largeTeamPairs;

        // calculate max pairs
        long maxPairs = getParticipants(n - m + 1);

        System.out.println(minPairs + " " + maxPairs);
    }

    private static long getParticipants(int teamSize) {
        return ((long) teamSize * (teamSize - 1)) / 2;
    }
}
