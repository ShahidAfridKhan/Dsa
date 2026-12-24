package NewSet.dsa.bst;

public class CreationOfBST {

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
    public static void main(String[] args) {
         Node root =new Node(10);

        root.left=new Node(20);
        root.right=new Node(30);

        //for Example
        /*
        Node shahid=new Node(10)
        then shahid 2 childs
        Shhiad.child1=new Child(20)
        shahid.child2=new Child(30)
         */

        System.out.println(" "+root.data+" ");
        System.out.println(root.left.data);
        System.out.println(root.right.data);




    }
}
