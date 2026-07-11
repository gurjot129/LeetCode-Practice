class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class Main {
    public static void main(String[] args) {

        Solution solution = new Solution();

        //test case #1
        Integer[] values = {3,9,20,null,null,15,7};
        TreeNode head = new TreeNode(values[0]);
        TreeNode curr = head;

        head.left = new TreeNode(values[1]);
        head.right = new TreeNode(values[2]);

        head.right.left = new TreeNode(values[5]);
        head.right.right = new TreeNode(values[6]);

        //inserts nodes into the tree
        //IGNORE this, this insert doesn't work for this problem...
//        for(int i = 1; i < values.length; ++i) {
//
//            curr = head;
//
//            if(values[i] != null) {
//
//                while(true) {
//
//                    if(values[i] < curr.val) {
//                        if(curr.left == null) {
//                            curr.left = new TreeNode(values[i]);
//                            break;
//                        } else {
//                            curr = curr.left;
//                        }
//
//                    } else {
//                        if(curr.right == null) {
//                            curr.right = new TreeNode(values[i]);
//                            break;
//                        } else {
//                            curr = curr.right;
//                        }
//                    }
//                }
//            }
//        }

        int result = solution.maxDepth(head);

        System.out.println("*** FINAL RESULTS ***");
        System.out.println("Solution: " + result);
    }
}