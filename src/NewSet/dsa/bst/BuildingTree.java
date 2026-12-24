package NewSet.dsa.bst;

public class BuildingTree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }


    static int i=-1;

    static Node Tree(int nums[]){
        i++;
        if(nums[i]==-1) return null;

        Node root=new Node(nums[i]);

        root.left=Tree(nums);
        root.right=Tree(nums);

        return root;
    }

    public static void preorder(Node root){
         if (root==null) return ;

        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void inorder(Node root){
        if (root==null) return ;

        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void postorder(Node root){
        if(root==null) return;

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }


    public static void main(String[] args) {

        int nums[]={1, 2, -1, -1, 3, -1, -1};

        Node result=Tree(nums);

        postorder(result);
        System.out.println();


    }
}
