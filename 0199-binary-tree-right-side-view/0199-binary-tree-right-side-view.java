/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int qs=q.size();
            for(int i=0;i<qs;i++){
                TreeNode f=q.remove();
                if(f.left!=null)
                q.add(f.left);
                if(f.right!=null)
                q.add(f.right);
                if(i==qs-1)
                ans.add(f.val);
            }
        }
        return ans;
    }
}