package advanced.medium;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Platform: HackerRank
 * Challenge: Java Visitor Pattern
 * Problem: https://www.hackerrank.com/challenges/java-vistor-pattern/problem?isFullScreen=true
 *
 * @author João Guedes (https://github.com/JoaoGuedesLuna)
 */
public class JavaVisitorPattern {
    public static void main(String[] args) {
        Tree root = solve();
        SumInLeavesVisitor vis1 = new SumInLeavesVisitor();
        ProductOfRedNodesVisitor vis2 = new ProductOfRedNodesVisitor();
        FancyVisitor vis3 = new FancyVisitor();

        root.accept(vis1);
        root.accept(vis2);
        root.accept(vis3);

        int res1 = vis1.getResult();
        int res2 = vis2.getResult();
        int res3 = vis3.getResult();

        System.out.println(res1);
        System.out.println(res2);
        System.out.println(res3);
    }

    public static Tree solve() {
        try (Scanner scanner = new Scanner(System.in)) {
            int n = scanner.nextInt();

            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = scanner.nextInt();

            Color[] colors = new Color[n];
            for (int i = 0; i < n; i++) colors[i] = scanner.nextInt() == 0 ? Color.RED : Color.GREEN;

            if (n == 1) return new TreeLeaf(values[0], colors[0], 0);

            List<List<Integer>> adj = new ArrayList<>(n);
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

            for (int i = 0; i < n - 1; i++) {
                int u = scanner.nextInt() - 1;
                int v = scanner.nextInt() - 1;
                adj.get(u).add(v);
                adj.get(v).add(u);
            }

            TreeNode root = new TreeNode(values[0], colors[0], 0);
            buildChildren(0, -1, root, values, colors, adj);
            return root;
        }
    }

    private static void buildChildren(int currentIdx, int parentIdx, TreeNode currentNode, int[] values, Color[] colors, List<List<Integer>> adj) {
        for (int neighborIdx : adj.get(currentIdx)) {
            if (neighborIdx == parentIdx) continue;

            int childDepth = currentNode.getDepth() + 1;
            boolean isLeaf = adj.get(neighborIdx).size() == 1;

            if (isLeaf) {
                currentNode.addChild(new TreeLeaf(values[neighborIdx], colors[neighborIdx], childDepth));
            } else {
                TreeNode childNode = new TreeNode(values[neighborIdx], colors[neighborIdx], childDepth);
                currentNode.addChild(childNode);
                buildChildren(neighborIdx, currentIdx, childNode, values, colors, adj);
            }
        }
    }

    private enum Color {
        RED,
        GREEN
    }

    private abstract static class Tree {
        private int value;
        private Color color;
        private int depth;

        public Tree(int value, Color color, int depth) {
            this.value = value;
            this.color = color;
            this.depth = depth;
        }

        public int getValue() { return value; }
        public Color getColor() { return color; }
        public int getDepth() { return depth; }

        public abstract void accept(TreeVis visitor);
    }

    private static class TreeNode extends Tree {
        private List<Tree> children = new ArrayList<>();

        public TreeNode(int value, Color color, int depth) {
            super(value, color, depth);
        }

        public void accept(TreeVis visitor) {
            visitor.visitNode(this);

            for (Tree child : children) {
                child.accept(visitor);
            }
        }

        public void addChild(Tree child) { children.add(child); }
    }

    private static class TreeLeaf extends Tree {
        public TreeLeaf(int value, Color color, int depth) {
            super(value, color, depth);
        }

        public void accept(TreeVis visitor) { visitor.visitLeaf(this); }
    }

    private abstract static class TreeVis {
        public abstract int getResult();
        public abstract void visitNode(TreeNode node);
        public abstract void visitLeaf(TreeLeaf leaf);
    }

    private static class SumInLeavesVisitor extends TreeVis {
        private int sum = 0;

        public int getResult() { return sum; }

        public void visitNode(TreeNode node) {}

        public void visitLeaf(TreeLeaf leaf) { sum += leaf.getValue(); }
    }

    private static class ProductOfRedNodesVisitor extends TreeVis {
        private static final int MOD = 1_000_000_007;

        private long product = 1;

        public int getResult() { return (int) product; }

        public void visitNode(TreeNode node) {
            if (node.getColor() == Color.RED) product = (product * node.getValue()) % MOD;
        }

        public void visitLeaf(TreeLeaf leaf) {
            if (leaf.getColor() == Color.RED) product = (product * leaf.getValue()) % MOD;
        }
    }

    private static class FancyVisitor extends TreeVis {
        private int evenDepthSum = 0;
        private int greenLeafSum = 0;

        public int getResult() { return Math.abs(evenDepthSum - greenLeafSum); }

        public void visitNode(TreeNode node) {
            if (node.getDepth() % 2 == 0) evenDepthSum += node.getValue();
        }

        public void visitLeaf(TreeLeaf leaf) {
            if (leaf.getColor() == Color.GREEN) greenLeafSum += leaf.getValue();
        }
    }
}
