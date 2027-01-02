import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        for (int _t = 0; _t < t; _t++) {
            int n = Integer.parseInt(in.readLine());
            int[] a = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            String s = in.readLine();

            TreeNode[] nodes = new TreeNode[n + 1];
            TreeNode root = new TreeNode(s.charAt(0));
            nodes[1] = root;
            for (int i = 0; i < n - 1; i++) {
                TreeNode node = new TreeNode(s.charAt(i + 1));
                nodes[i + 2] = node;
                nodes[a[i]].children.add(node);
            }

            System.out.println(nodes[1].getBalancedSubtrees()[2]);

        }
    }

    private static class TreeNode {
        public ArrayList<TreeNode> children = new ArrayList<>();
        public char color;

        public TreeNode(char color) {
            this.color = color;
        }

        public int[] getBalancedSubtrees() {
            int[] res = { 0, 0, 0 };
            if (color == 'W') {
                res[0]++;
            } else {
                res[1]++;
            }

            for (TreeNode child : children) {
                int[] childRes = child.getBalancedSubtrees();
                res[0] += childRes[0];
                res[1] += childRes[1];
                res[2] += childRes[2];
            }

            if (res[0] == res[1]) {
                res[2]++;
            }

            return res;
        }
    }
}
