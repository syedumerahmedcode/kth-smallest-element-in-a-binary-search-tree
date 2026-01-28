public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        /**
         * Given the root of a binary search tree, and an integer k, return the kth smallest value (1-indexed) of all the values of the nodes in the tree.
        
        
        
        Example 1:
        
        
        Input: root = [3,1,4,null,2], k = 1
        Output: 1
        Example 2:
        
        
        Input: root = [5,3,6,2,4,null,null,1], k = 3
        Output: 3
        
         */
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(8);
        // Finding the 3rd smallest element (should be 4)
        int k = 3;

        Solution solution = new Solution();
        int result = solution.kthSmallest(root, k);
        System.out.println("The kth element at position : "+k+" in the Binary Search Tree constructed above should be: "+result);
    }
}
