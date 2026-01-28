
import java.util.ArrayList;

public class Solution {

    public int kthSmallest(TreeNode root, int k) {
        /**
         * Due to the nature of inOrder traversal, the resulting arraylist will be sorted 
         * in ascending order. After that, we simply kth-1 element. 
         * 
         * Why k-1? because our array list is 0inde based where the problem statement 
         * requires 1-index based answer. 
         */
        ArrayList<Integer> nums = inOrder(root, new ArrayList<>());
        /**
         * return the k-1 sub elemnt from the list
         */
        return nums.get(k - 1);
    }
    
    private ArrayList<Integer> inOrder(TreeNode root, ArrayList<Integer> arr) {
        /**
         * Terminating case
         */
        if (root == null) {
            return arr;
        }
        /**
         * InOrder traversal: left-->node-->right
         */
        inOrder(root.left, arr);
        arr.add(root.val);
        inOrder(root.right, arr);
        return arr;
    }

}
