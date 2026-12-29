
class Solution {
    public int goodNodes(TreeNode root) {

        if (root == null) {
            return 0;
        }

        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(root, root.val));

        int count = 0;

        while (!queue.isEmpty()) {

            Pair current = queue.poll();

            TreeNode node = current.node;
            int maxSoFar = current.maxSoFar;

            // Check whether current node is good
            if (node.val >= maxSoFar) {
                count++;
            }

            // Update maximum value on this path
            int newMax = Math.max(maxSoFar, node.val);

            if (node.left != null) {
                queue.offer(new Pair(node.left, newMax));
            }

            if (node.right != null) {
                queue.offer(new Pair(node.right, newMax));
            }
        }

        return count;
    }

    class Pair {
        TreeNode node;
        int maxSoFar;

        Pair(TreeNode node, int maxSoFar) {
            this.node = node;
            this.maxSoFar = maxSoFar;
        }
    }
}
