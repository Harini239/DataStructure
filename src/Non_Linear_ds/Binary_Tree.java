package Non_Linear_ds;

public class Binary_Tree {
 
	class Node {
	    int data;
	    Node left, right;

	    Node(int value) {
	        data = value;
	        left = right = null;
	    }
	}

	
	    Node root;

	    
	    Node insert(Node root, int key) {
	        if (root == null) {
	            return new Node(key);
	        }
	        if (key < root.data) {
	            root.left = insert(root.left, key);
	        } else if (key > root.data) {
	            root.right = insert(root.right, key);
	        }
	        return root;
	    }

	    
	    void inorder(Node root) {
	        if (root != null) {
	            inorder(root.left);
	            System.out.print(root.data + " ");
	            inorder(root.right);
	        }
	    }

	    
	    void preorder(Node root) {
	        if (root != null) {
	            System.out.print(root.data + " ");
	            preorder(root.left);
	            preorder(root.right);
	        }
	    }

	  
	    void postorder(Node root) {
	        if (root != null) {
	            postorder(root.left);
	            postorder(root.right);
	            System.out.print(root.data + " ");
	        }
	    }

	  
	    public static void main(String[] args) {
	        Binary_Tree tree = new Binary_Tree();

	      
	        int[] values = {26, 22, 120, 70, 7, 11, 6};
	        for (int val : values) {
	            tree.root = tree.insert(tree.root, val);
	        }

	     
	        System.out.print("Inorder Traversal   : ");
	        tree.inorder(tree.root);
	        System.out.println();

	        System.out.print("Preorder Traversal  : ");
	        tree.preorder(tree.root);
	        System.out.println();

	        System.out.print("Postorder Traversal : ");
	        tree.postorder(tree.root);
	        System.out.println();
	    }
	}
