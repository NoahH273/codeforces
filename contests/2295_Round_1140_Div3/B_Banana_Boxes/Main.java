import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main (String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int boxCount = Integer.parseInt(in.readLine());
            int[] boxes = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            
            Map<Integer, Integer> indices = new HashMap<>();
            for (int i = 0; i < boxCount; i++) {
                indices.put(boxes[i], i);
            }

            int pos = 0;
            long cost = 0;
            for (int i = boxCount; i >= 1; i--) {
                int nextPos = indices.get(i);
                cost += Math.abs(nextPos - pos);
                pos = nextPos;
            }

            System.out.println(cost);
        }
    }
}