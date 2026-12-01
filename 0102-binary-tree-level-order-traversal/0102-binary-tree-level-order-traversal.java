class Solution {
    public static int Hight_Tree(TreeNode root){
        if(root==null) return 0;
        if(root.left==null && root.right==null) return 0;
        return (1+ Math.max(Hight_Tree(root.left),Hight_Tree(root.right)));
    }
    public void Nth_Level(TreeNode x,int n,List<Integer> num){
         if(x==null) return;
         if(n==1) {
            num.add(x.val);
            return;
        } 
        Nth_Level(x.left,n-1,num);
        Nth_Level(x.right,n-1,num);
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        int level=Hight_Tree(root)+1; 
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return new ArrayList<>();
        for(int i=1;i<=level;i++){
            List<Integer> num = new ArrayList<>();
            Nth_Level(root, i,num );
            ans.add(num);
        } 
        return ans;
    }
}