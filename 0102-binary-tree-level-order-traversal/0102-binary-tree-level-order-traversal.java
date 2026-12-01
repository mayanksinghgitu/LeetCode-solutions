
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> qu = new LinkedList<>();
        List<List<Integer>> list=new ArrayList<>();
        if (root != null) qu.offer(root);
        else return new ArrayList<List<Integer>>();
        while (!qu.isEmpty()) {
            int size = qu.size();
            List<Integer> ans=new ArrayList<>();
            for (int i = 0; i < size; i++) {
            TreeNode prt = qu.poll();

            ans.add(prt.val);

            if (prt.left != null) qu.offer(prt.left);
            if (prt.right != null) qu.offer(prt.right);
        }
            list.add(ans);
        }
        return list;
        
    }
}