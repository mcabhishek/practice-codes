class Node
{
  int node;
  Node left,right;
  Node(int value){
    node=value;
    left=right=null;
  }
}
class Tree
{
  Node root;
  Node insert(Node root,int value)
  {
    if(root==null)
    {
      return new Node(value);
    }
    if(value<root.node)
    {
      root.left=insert(root.left,value);
    }
    else if(value>root.node)
    {
      root.right=insert(root.right,value);
    }
    return root;
  }
  void preorder(Node root)
  {
    if(root!=null)
    {
      System.out.print(root.node+" ");
      preorder(root.left);
      preorder(root.right);
    }
  }
  public static void main(String args[])
  {
    Tree tree=new Tree();
    int[] tree_arr={1,2,3,1,2,3,8};
    for(int treearr:tree_arr)
    {
      tree.root=tree.insert(tree.root,treearr);
    }
    tree.preorder(tree.root);
  }
}
