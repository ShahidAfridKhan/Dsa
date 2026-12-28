package NewSet.dsa.bst;
import java.util.*;
public class Practice {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    static int i=-1;

    public static Node tree(int nums[]){
        i++;

        if(nums[i]==-1){
            return null;
        }

        Node root=new Node(nums[i]);

        root.left=tree(nums);
        root.right=tree(nums);

        return root;
    }

    public static void inorder(Node root){
        if(root==null) return;

        inorder(root.left);
        System.out.println(root.data+" ");
        inorder(root.right);
    }
    public static void preorder(Node root){
        if(root==null) return;

        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);

    }
    public static void postorder(Node root){
        if(root==null) return;

        postorder(root.left);
        postorder(root.right);

        System.out.print(root.data+" ");
    }

    public static void levelorder(Node root){

        Queue <Node> q=new LinkedList<>();

        q.add(root);

        while(q.size()>0){
            Node current=q.peek();

            q.remove();

            System.out.print(current.data+" ");

            if(current.left!=null) {
                q.add(current.left);
            }
            if(current.right!=null){
                q.add(current.right);
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int nums[]={10,20,-1,40,-1,-1,30,50,-1,-1,-1};

        Node rassul=tree(nums);

        levelorder(rassul);


    }
}
